package com.m3connect.fullstack_task.tariffs;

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
@RequestMapping(value = "/api/tariffs", produces = MediaType.APPLICATION_JSON_VALUE)
public class TariffsResource {

    private final TariffsService tariffsService;

    public TariffsResource(final TariffsService tariffsService) {
        this.tariffsService = tariffsService;
    }

    @GetMapping
    public ResponseEntity<List<TariffsDTO>> getAllTariffs() {
        return ResponseEntity.ok(tariffsService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TariffsDTO> getTariffs(@PathVariable(name = "id") final Long id) {
        return ResponseEntity.ok(tariffsService.get(id));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<Long> createTariffs(@RequestBody @Valid final TariffsDTO tariffsDTO) {
        final Long createdId = tariffsService.create(tariffsDTO);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Long> updateTariffs(@PathVariable(name = "id") final Long id,
            @RequestBody @Valid final TariffsDTO tariffsDTO) {
        tariffsService.update(id, tariffsDTO);
        return ResponseEntity.ok(id);
    }

    @DeleteMapping("/{id}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteTariffs(@PathVariable(name = "id") final Long id) {
        tariffsService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
