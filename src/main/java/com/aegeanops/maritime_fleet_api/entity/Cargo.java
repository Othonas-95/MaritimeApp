package com.aegeanops.maritime_fleet_api.entity;

import com.aegeanops.maritime_fleet_api.entity.enums.CargoType;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "cargos")
public class Cargo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "voyage_id", nullable = false)
    private Voyage voyage;

    @Column(name = "tracking_number", nullable = false, unique = true, length = 50)
    private String trackingNumber;

    @Column(nullable = false, length = 255)
    private String description;

    @Column(name = "weight_tons", nullable = false, precision = 12, scale = 2)
    private BigDecimal weightTons;

    @Enumerated(EnumType.STRING)
    @Column(name = "cargo_type", nullable = false, length = 50)
    private CargoType cargoType;

    public Cargo() {}

    public Cargo(Voyage voyage, String trackingNumber, String description, BigDecimal weightTons, CargoType cargoType) {
        this.voyage = voyage;
        this.trackingNumber = trackingNumber;
        this.description = description;
        this.weightTons = weightTons;
        this.cargoType = cargoType;
    }

    public Long getId() { return id; }
    public Voyage getVoyage() { return voyage; }
    public void setVoyage(Voyage voyage) { this.voyage = voyage; }
    public String getTrackingNumber() { return trackingNumber; }
    public void setTrackingNumber(String trackingNumber) { this.trackingNumber = trackingNumber; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public BigDecimal getWeightTons() { return weightTons; }
    public void setWeightTons(BigDecimal weightTons) { this.weightTons = weightTons; }
    public CargoType getCargoType() { return cargoType; }
    public void setCargoType(CargoType cargoType) { this.cargoType = cargoType; }
}
