package com.m3connect.fullstack_task.feature_locales;

import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping(value = "/api/featureLocales", produces = MediaType.APPLICATION_JSON_VALUE)
public class FeatureLocalesResource {

    private final FeatureLocalesService featureLocalesService;

    public FeatureLocalesResource(final FeatureLocalesService featureLocalesService) {
        this.featureLocalesService = featureLocalesService;
    }

    @GetMapping
    public ResponseEntity<List<FeatureLocalesDTO>> getAllFeatureLocaless() {
        return ResponseEntity.ok(featureLocalesService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FeatureLocalesDTO> getFeatureLocales(
            @PathVariable(name = "id") final Long id) {
        return ResponseEntity.ok(featureLocalesService.get(id));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createFeatureLocales(
            @RequestBody @Valid final FeatureLocalesDTO featureLocalesDTO) {
        final Long createdId = featureLocalesService.create(featureLocalesDTO);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Long> updateFeatureLocales(@PathVariable(name = "id") final Long id,
            @RequestBody @Valid final FeatureLocalesDTO featureLocalesDTO) {
        featureLocalesService.update(id, featureLocalesDTO);
        return ResponseEntity.ok(id);
    }

    @DeleteMapping("/{id}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteFeatureLocales(@PathVariable(name = "id") final Long id) {
        featureLocalesService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
