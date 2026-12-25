package com.aegeanops.maritime_fleet_api.controller;

import com.aegeanops.maritime_fleet_api.dto.CargoRequestDTO;
import com.aegeanops.maritime_fleet_api.dto.CargoResponseDTO;
import com.aegeanops.maritime_fleet_api.service.CargoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/cargo")
public class CargoController {

    private final CargoService cargoService;

    public CargoController(CargoService cargoService) {
        this.cargoService = cargoService;
    }

    @GetMapping
    public List<CargoResponseDTO> getAll(@RequestParam(required = false) Long voyageId) {
        return cargoService.getAll(voyageId);
    }

    @GetMapping("/{id}")
    public CargoResponseDTO getById(@PathVariable Long id) {
        return cargoService.getById(id);
    }

    @PostMapping
    public ResponseEntity<CargoResponseDTO> create(@Valid @RequestBody CargoRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(cargoService.create(request));
    }

    @PutMapping("/{id}")
    public CargoResponseDTO update(@PathVariable Long id, @Valid @RequestBody CargoRequestDTO request) {
        return cargoService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        cargoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}