package com.m3connect.fullstack_task.tariff_feature_values;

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
@RequestMapping(value = "/api/tariffFeatureValues", produces = MediaType.APPLICATION_JSON_VALUE)
public class TariffFeatureValuesResource {

    private final TariffFeatureValuesService tariffFeatureValuesService;

    public TariffFeatureValuesResource(
            final TariffFeatureValuesService tariffFeatureValuesService) {
        this.tariffFeatureValuesService = tariffFeatureValuesService;
    }

    @GetMapping
    public ResponseEntity<List<TariffFeatureValuesDTO>> getAllTariffFeatureValuess() {
        return ResponseEntity.ok(tariffFeatureValuesService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TariffFeatureValuesDTO> getTariffFeatureValues(
            @PathVariable(name = "id") final Long id) {
        return ResponseEntity.ok(tariffFeatureValuesService.get(id));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createTariffFeatureValues(
            @RequestBody @Valid final TariffFeatureValuesDTO tariffFeatureValuesDTO) {
        final Long createdId = tariffFeatureValuesService.create(tariffFeatureValuesDTO);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Long> updateTariffFeatureValues(@PathVariable(name = "id") final Long id,
            @RequestBody @Valid final TariffFeatureValuesDTO tariffFeatureValuesDTO) {
        tariffFeatureValuesService.update(id, tariffFeatureValuesDTO);
        return ResponseEntity.ok(id);
    }

    @DeleteMapping("/{id}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteTariffFeatureValues(
            @PathVariable(name = "id") final Long id) {
        tariffFeatureValuesService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
