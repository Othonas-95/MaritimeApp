package com.aegeanops.maritime_fleet_api.service;

import com.aegeanops.maritime_fleet_api.dto.CargoRequestDTO;
import com.aegeanops.maritime_fleet_api.dto.CargoResponseDTO;
import com.aegeanops.maritime_fleet_api.entity.Cargo;
import com.aegeanops.maritime_fleet_api.entity.Voyage;
import com.aegeanops.maritime_fleet_api.exception.DuplicateResourceException;
import com.aegeanops.maritime_fleet_api.exception.ResourceNotFoundException;
import com.aegeanops.maritime_fleet_api.repository.ICargoRepository;
import com.aegeanops.maritime_fleet_api.repository.IVoyageRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class CargoService {

    private final ICargoRepository cargoRepository;
    private final IVoyageRepository voyageRepository;

    public CargoService(ICargoRepository cargoRepository, IVoyageRepository voyageRepository) {
        this.cargoRepository = cargoRepository;
        this.voyageRepository = voyageRepository;
    }

    public List<CargoResponseDTO> getAll(Long voyageId) {
        List<Cargo> cargos = (voyageId != null)
                ? cargoRepository.findByVoyageId(voyageId)
                : cargoRepository.findAll();
        return cargos.stream().map(CargoResponseDTO::from).toList();
    }

    public CargoResponseDTO getById(Long id) {
        Cargo cargo = cargoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cargo not found with id: " + id));
        return CargoResponseDTO.from(cargo);
    }

    @Transactional
    public CargoResponseDTO create(CargoRequestDTO request) {
        if (cargoRepository.existsByTrackingNumber(request.trackingNumber())) {
            throw new DuplicateResourceException("Cargo already exists with tracking number: " + request.trackingNumber());
        }

        Voyage voyage = voyageRepository.findById(request.voyageId())
                .orElseThrow(() -> new ResourceNotFoundException("Voyage not found with id: " + request.voyageId()));

        Cargo cargo = new Cargo(
                voyage,
                request.trackingNumber(),
                request.description(),
                request.weightTons(),
                request.cargoType()
        );
        return CargoResponseDTO.from(cargoRepository.save(cargo));
    }

    @Transactional
    public CargoResponseDTO update(Long id, CargoRequestDTO request) {
        Cargo cargo = cargoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cargo not found with id: " + id));

        if (!cargo.getTrackingNumber().equals(request.trackingNumber())
                && cargoRepository.existsByTrackingNumber(request.trackingNumber())) {
            throw new DuplicateResourceException("Cargo already exists with tracking number: " + request.trackingNumber());
        }

        Voyage voyage = voyageRepository.findById(request.voyageId())
                .orElseThrow(() -> new ResourceNotFoundException("Voyage not found with id: " + request.voyageId()));

        cargo.setVoyage(voyage);
        cargo.setTrackingNumber(request.trackingNumber());
        cargo.setDescription(request.description());
        cargo.setWeightTons(request.weightTons());
        cargo.setCargoType(request.cargoType());

        return CargoResponseDTO.from(cargoRepository.save(cargo));
    }

    @Transactional
    public void delete(Long id) {
        if (!cargoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Cargo not found with id: " + id);
        }
        cargoRepository.deleteById(id);
    }
}