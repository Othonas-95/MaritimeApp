package com.aegeanops.maritime_fleet_api.service;

import com.aegeanops.maritime_fleet_api.dto.VoyageRequestDTO;
import com.aegeanops.maritime_fleet_api.dto.VoyageResponseDTO;
import com.aegeanops.maritime_fleet_api.entity.Port;
import com.aegeanops.maritime_fleet_api.entity.Vessel;
import com.aegeanops.maritime_fleet_api.entity.Voyage;
import com.aegeanops.maritime_fleet_api.entity.enums.VoyageStatus;
import com.aegeanops.maritime_fleet_api.exception.ResourceNotFoundException;
import com.aegeanops.maritime_fleet_api.repository.IPortRepository;
import com.aegeanops.maritime_fleet_api.repository.IVesselRepository;
import com.aegeanops.maritime_fleet_api.repository.IVoyageRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.ZoneOffset;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class VoyageService {

    private final IVoyageRepository voyageRepository;
    private final IVesselRepository vesselRepository;
    private final IPortRepository portRepository;

    public VoyageService(
            IVoyageRepository voyageRepository,
            IVesselRepository vesselRepository,
            IPortRepository portRepository
    ) {
        this.voyageRepository = voyageRepository;
        this.vesselRepository = vesselRepository;
        this.portRepository = portRepository;
    }

    public List<VoyageResponseDTO> getAll(VoyageStatus status) {
        List<Voyage> voyages = (status != null)
                ? voyageRepository.findByStatus(status)
                : voyageRepository.findAll();
        return voyages.stream().map(VoyageResponseDTO::from).toList();
    }

    public VoyageResponseDTO getById(Long id) {
        Voyage voyage = voyageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Voyage not found with id: " + id));
        return VoyageResponseDTO.from(voyage);
    }

    @Transactional
    public VoyageResponseDTO create(VoyageRequestDTO request) {
        if (request.originPortId().equals(request.destinationPortId())) {
            throw new IllegalArgumentException("Origin and destination ports cannot be the same");
        }
        if (!request.arrivalTime().isAfter(request.departureTime())) {
            throw new IllegalArgumentException("Arrival time must be after departure time");
        }

        Vessel vessel = vesselRepository.findById(request.vesselId())
                .orElseThrow(() -> new ResourceNotFoundException("Vessel not found with id: " + request.vesselId()));
        Port originPort = portRepository.findById(request.originPortId())
                .orElseThrow(() -> new ResourceNotFoundException("Origin port not found with id: " + request.originPortId()));
        Port destinationPort = portRepository.findById(request.destinationPortId())
                .orElseThrow(() -> new ResourceNotFoundException("Destination port not found with id: " + request.destinationPortId()));

        VoyageStatus status = (request.status() != null) ? request.status() : VoyageStatus.SCHEDULED;

        Voyage voyage = new Voyage(
                request.voyageCode(),
                vessel,
                originPort,
                destinationPort,
                request.departureTime().atOffset(ZoneOffset.UTC),
                request.arrivalTime().atOffset(ZoneOffset.UTC),
                status
        );

        return VoyageResponseDTO.from(voyageRepository.save(voyage));
    }

    @Transactional
    public VoyageResponseDTO update(Long id, VoyageRequestDTO request) {
        Voyage voyage = voyageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Voyage not found with id: " + id));

        if (request.originPortId().equals(request.destinationPortId())) {
            throw new IllegalArgumentException("Origin and destination ports cannot be the same");
        }
        if (!request.arrivalTime().isAfter(request.departureTime())) {
            throw new IllegalArgumentException("Arrival time must be after departure time");
        }

        Vessel vessel = vesselRepository.findById(request.vesselId())
                .orElseThrow(() -> new ResourceNotFoundException("Vessel not found with id: " + request.vesselId()));
        Port originPort = portRepository.findById(request.originPortId())
                .orElseThrow(() -> new ResourceNotFoundException("Origin port not found with id: " + request.originPortId()));
        Port destinationPort = portRepository.findById(request.destinationPortId())
                .orElseThrow(() -> new ResourceNotFoundException("Destination port not found with id: " + request.destinationPortId()));

        voyage.setVessel(vessel);
        voyage.setOriginPort(originPort);
        voyage.setDestinationPort(destinationPort);
        voyage.setDepartureTime(request.departureTime().atOffset(ZoneOffset.UTC));
        voyage.setEstimatedArrivalTime(request.arrivalTime().atOffset(ZoneOffset.UTC));
        if (request.status() != null) {
            voyage.setStatus(request.status());
        }

        return VoyageResponseDTO.from(voyageRepository.save(voyage));
    }

    @Transactional
    public void delete(Long id) {
        if (!voyageRepository.existsById(id)) {
            throw new ResourceNotFoundException("Voyage not found with id: " + id);
        }
        voyageRepository.deleteById(id);
    }
}
