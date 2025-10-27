package com.m3connect.fullstack_task.features;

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
@RequestMapping(value = "/api/features", produces = MediaType.APPLICATION_JSON_VALUE)
public class FeaturesResource {

    private final FeaturesService featuresService;

    public FeaturesResource(final FeaturesService featuresService) {
        this.featuresService = featuresService;
    }

    @GetMapping
    public ResponseEntity<List<FeaturesDTO>> getAllFeaturess() {
        return ResponseEntity.ok(featuresService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FeaturesDTO> getFeatures(@PathVariable(name = "id") final Long id) {
        return ResponseEntity.ok(featuresService.get(id));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createFeatures(@RequestBody @Valid final FeaturesDTO featuresDTO) {
        final Long createdId = featuresService.create(featuresDTO);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Long> updateFeatures(@PathVariable(name = "id") final Long id,
            @RequestBody @Valid final FeaturesDTO featuresDTO) {
        featuresService.update(id, featuresDTO);
        return ResponseEntity.ok(id);
    }

    @DeleteMapping("/{id}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteFeatures(@PathVariable(name = "id") final Long id) {
        featuresService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
