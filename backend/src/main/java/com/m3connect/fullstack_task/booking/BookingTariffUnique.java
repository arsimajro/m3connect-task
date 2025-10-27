package com.m3connect.fullstack_task.booking;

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
 * Validate that the tariff value isn't taken yet.
 */
@Target({ FIELD, METHOD, ANNOTATION_TYPE })
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Constraint(
        validatedBy = BookingTariffUnique.BookingTariffUniqueValidator.class
)
public @interface BookingTariffUnique {

    String message() default "{Exists.booking.tariff}";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    class BookingTariffUniqueValidator implements ConstraintValidator<BookingTariffUnique, Long> {

        private final BookingService bookingService;
        private final HttpServletRequest request;

        public BookingTariffUniqueValidator(final BookingService bookingService,
                final HttpServletRequest request) {
            this.bookingService = bookingService;
            this.request = request;
        }

        @Override
        public boolean isValid(final Long value, final ConstraintValidatorContext cvContext) {
            if (value == null) {
                // no value present
                return true;
            }
            @SuppressWarnings("unchecked") final Map<String, String> pathVariables =
                    ((Map<String, String>)request.getAttribute(HandlerMapping.URI_TEMPLATE_VARIABLES_ATTRIBUTE));
            final String currentId = pathVariables.get("id");
            if (currentId != null && value.equals(bookingService.get(Long.parseLong(currentId)).getTariff())) {
                // value hasn't changed
                return true;
            }
            return !bookingService.tariffExists(value);
        }

    }

}
