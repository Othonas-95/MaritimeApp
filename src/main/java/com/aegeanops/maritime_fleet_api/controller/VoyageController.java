package com.aegeanops.maritime_fleet_api.controller;

import com.aegeanops.maritime_fleet_api.dto.VoyageRequestDTO;
import com.aegeanops.maritime_fleet_api.dto.VoyageResponseDTO;
import com.aegeanops.maritime_fleet_api.entity.enums.VoyageStatus;
import com.aegeanops.maritime_fleet_api.service.VoyageService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/voyages")
public class VoyageController {

    private final VoyageService voyageService;

    public VoyageController(VoyageService voyageService) {
        this.voyageService = voyageService;
    }

    @GetMapping
    public List<VoyageResponseDTO> getAll(@RequestParam(required = false) VoyageStatus status) {
        return voyageService.getAll(status);
    }

    @GetMapping("/{id}")
    public VoyageResponseDTO getById(@PathVariable Long id) {
        return voyageService.getById(id);
    }

    @PostMapping
    public ResponseEntity<VoyageResponseDTO> create(@Valid @RequestBody VoyageRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(voyageService.create(request));
    }

    @PutMapping("/{id}")
    public VoyageResponseDTO update(@PathVariable Long id, @Valid @RequestBody VoyageRequestDTO request) {
        return voyageService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        voyageService.delete(id);
        return ResponseEntity.noContent().build();
    }
}