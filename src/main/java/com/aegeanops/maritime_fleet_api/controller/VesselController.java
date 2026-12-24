package com.aegeanops.maritime_fleet_api.controller;

import com.aegeanops.maritime_fleet_api.dto.VesselRequestDTO;
import com.aegeanops.maritime_fleet_api.dto.VesselResponseDTO;
import com.aegeanops.maritime_fleet_api.entity.enums.VesselStatus;
import com.aegeanops.maritime_fleet_api.service.VesselService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

    @RestController
    @RequestMapping("/api/v1/vessels")
    public class VesselController {

        private final VesselService vesselService;

        public VesselController(VesselService vesselService) {
            this.vesselService = vesselService;
        }

        @GetMapping
        public List<VesselResponseDTO> getAll(@RequestParam(required = false) VesselStatus status) {
            return vesselService.getAll(status);
        }

        @GetMapping("/{id}")
        public VesselResponseDTO getById(@PathVariable Long id) {
            return vesselService.getById(id);
        }

        @PostMapping
        public ResponseEntity<VesselResponseDTO> create(@Valid @RequestBody VesselRequestDTO request) {
            return ResponseEntity.status(HttpStatus.CREATED).body(vesselService.create(request));
        }

        @PutMapping("/{id}")
        public VesselResponseDTO update(@PathVariable Long id, @Valid @RequestBody VesselRequestDTO request) {
            return vesselService.update(id, request);
        }

        @DeleteMapping("/{id}")
        public ResponseEntity<Void> delete(@PathVariable Long id) {
            vesselService.delete(id);
            return ResponseEntity.noContent().build();
        }
    }
