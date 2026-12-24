package com.aegeanops.maritime_fleet_api.service;

import com.aegeanops.maritime_fleet_api.dto.PortRequestDTO;
import com.aegeanops.maritime_fleet_api.dto.PortResponseDTO;
import com.aegeanops.maritime_fleet_api.entity.Port;
import com.aegeanops.maritime_fleet_api.exception.DuplicateResourceException;
import com.aegeanops.maritime_fleet_api.exception.ResourceNotFoundException;
import com.aegeanops.maritime_fleet_api.repository.IPortRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class PortService {

    private final IPortRepository portRepository;

    public PortService(IPortRepository portRepository) {
        this.portRepository = portRepository;
    }

    public List<PortResponseDTO> getAll() {
        return portRepository.findAll().stream()
                .map(PortResponseDTO::from)
                .toList();
    }

    public PortResponseDTO getById(Long id) {
        Port port = portRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Port not found with id: " + id));
        return PortResponseDTO.from(port);
    }

    @Transactional
    public PortResponseDTO create(PortRequestDTO request) {
        if (portRepository.existsByUnLocode(request.unLocode())) {
            throw new DuplicateResourceException("Port already exists with UN/LOCODE: " + request.unLocode());
        }
        Port port = new Port(
                request.unLocode(),
                request.name(),
                request.country()
        );
        return PortResponseDTO.from(portRepository.save(port));
    }

    @Transactional
    public PortResponseDTO update(Long id, PortRequestDTO request) {
        Port port = portRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Port not found with id: " + id));

        if (!port.getUnLocode().equals(request.unLocode())
                && portRepository.existsByUnLocode(request.unLocode())) {
            throw new DuplicateResourceException("Port already exists with UN/LOCODE: " + request.unLocode());
        }

        port.setUnLocode(request.unLocode());
        port.setName(request.name());
        port.setCountry(request.country());
        return PortResponseDTO.from(portRepository.save(port));
    }

    @Transactional
    public void delete(Long id) {
        if (!portRepository.existsById(id)) {
            throw new ResourceNotFoundException("Port not found with id: " + id);
        }
        portRepository.deleteById(id);
    }
}