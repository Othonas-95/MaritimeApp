package com.aegeanops.maritime_fleet_api.controller;

import com.aegeanops.maritime_fleet_api.dto.PortRequestDTO;
import com.aegeanops.maritime_fleet_api.dto.PortResponseDTO;
import com.aegeanops.maritime_fleet_api.service.PortService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/ports")
public class PortController {

    private final PortService portService;

    public PortController(PortService portService) {
        this.portService = portService;
    }

    @GetMapping
    public List<PortResponseDTO> getAll() {
        return portService.getAll();
    }

    @GetMapping("/{id}")
    public PortResponseDTO getById(@PathVariable Long id) {
        return portService.getById(id);
    }

    @PostMapping
    public ResponseEntity<PortResponseDTO> create(@Valid @RequestBody PortRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(portService.create(request));
    }

    @PutMapping("/{id}")
    public PortResponseDTO update(@PathVariable Long id, @Valid @RequestBody PortRequestDTO request) {
        return portService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        portService.delete(id);
        return ResponseEntity.noContent().build();
    }
}