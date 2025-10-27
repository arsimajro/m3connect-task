package com.m3connect.fullstack_task.features;

import static java.lang.annotation.ElementType.ANNOTATION_TYPE;
import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.METHOD;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Constraint;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import jakarta.validation.Payload;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Map;
import org.springframework.web.servlet.HandlerMapping;


/**
 * Validate that the key value isn't taken yet.
 */
@Target({ FIELD, METHOD, ANNOTATION_TYPE })
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Constraint(
        validatedBy = FeaturesKeyUnique.FeaturesKeyUniqueValidator.class
)
public @interface FeaturesKeyUnique {

    String message() default "{Exists.features.key}";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    class FeaturesKeyUniqueValidator implements ConstraintValidator<FeaturesKeyUnique, String> {

        private final FeaturesService featuresService;
        private final HttpServletRequest request;

        public FeaturesKeyUniqueValidator(final FeaturesService featuresService,
                final HttpServletRequest request) {
            this.featuresService = featuresService;
            this.request = request;
        }

        @Override
        public boolean isValid(final String value, final ConstraintValidatorContext cvContext) {
            if (value == null) {
                // no value present
                return true;
            }
            @SuppressWarnings("unchecked") final Map<String, String> pathVariables =
                    ((Map<String, String>)request.getAttribute(HandlerMapping.URI_TEMPLATE_VARIABLES_ATTRIBUTE));
            final String currentId = pathVariables.get("id");
            if (currentId != null && value.equalsIgnoreCase(featuresService.get(Long.parseLong(currentId)).getKey())) {
                // value hasn't changed
                return true;
            }
            return !featuresService.keyExists(value);
        }

    }

}
