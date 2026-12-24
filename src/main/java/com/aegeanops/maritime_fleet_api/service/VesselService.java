package com.aegeanops.maritime_fleet_api.service;

import com.aegeanops.maritime_fleet_api.dto.VesselRequestDTO;
import com.aegeanops.maritime_fleet_api.dto.VesselResponseDTO;
import com.aegeanops.maritime_fleet_api.entity.Vessel;
import com.aegeanops.maritime_fleet_api.entity.enums.VesselStatus;
import com.aegeanops.maritime_fleet_api.exception.DuplicateResourceException;
import com.aegeanops.maritime_fleet_api.exception.ResourceNotFoundException;
import com.aegeanops.maritime_fleet_api.repository.IVesselRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class VesselService {

    private final IVesselRepository vesselRepository;

    public VesselService(IVesselRepository vesselRepository) {
        this.vesselRepository = vesselRepository;
    }

    public List<VesselResponseDTO> getAll(VesselStatus status) {
        List<Vessel> vessels = (status != null)
                ? vesselRepository.findByStatus(status)
                : vesselRepository.findAll();
        return vessels.stream().map(VesselResponseDTO::from).toList();
    }

    public VesselResponseDTO getById(Long id) {
        Vessel vessel = vesselRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vessel not found with id: " + id));
        return VesselResponseDTO.from(vessel);
    }

    @Transactional
    public VesselResponseDTO create(VesselRequestDTO request) {
        if (vesselRepository.existsByImoNumber(request.imoNumber())) {
            throw new DuplicateResourceException("Vessel already exists with IMO: " + request.imoNumber());
        }
        Vessel vessel = new Vessel(
                request.imoNumber(),
                request.name(),
                request.vesselType(),
                request.dwtCapacity(),
                request.status()
        );
        return VesselResponseDTO.from(vesselRepository.save(vessel));
    }

    @Transactional
    public VesselResponseDTO update(Long id, VesselRequestDTO request) {
        Vessel vessel = vesselRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vessel not found with id: " + id));

        if (!vessel.getImoNumber().equals(request.imoNumber())
                && vesselRepository.existsByImoNumber(request.imoNumber())) {
            throw new DuplicateResourceException("Vessel already exists with IMO: " + request.imoNumber());
        }

        vessel.setImoNumber(request.imoNumber());
        vessel.setName(request.name());
        vessel.setVesselType(request.vesselType());
        vessel.setDwtCapacity(request.dwtCapacity());
        vessel.setStatus(request.status());
        return VesselResponseDTO.from(vesselRepository.save(vessel));
    }

    @Transactional
    public void delete(Long id) {
        if (!vesselRepository.existsById(id)) {
            throw new ResourceNotFoundException("Vessel not found with id: " + id);
        }
        vesselRepository.deleteById(id);
    }
}