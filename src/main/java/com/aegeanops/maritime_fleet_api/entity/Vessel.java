package com.aegeanops.maritime_fleet_api.entity;

import com.aegeanops.maritime_fleet_api.entity.enums.VesselStatus;
import com.aegeanops.maritime_fleet_api.entity.enums.VesselType;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "vessels")
public class Vessel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "imo_number", nullable = false, unique = true, length = 7)
    private String imoNumber;

    @Column(nullable = false, length = 150)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "vessel_type", nullable = false, length = 50)
    private VesselType vesselType;

    @Column(name = "dwt_capacity", nullable = false, precision = 12, scale = 2)
    private BigDecimal dwtCapacity;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private VesselStatus status;

    public Vessel() {}

    public Vessel(String imoNumber, String name, VesselType vesselType, BigDecimal dwtCapacity, VesselStatus status) {
        this.imoNumber = imoNumber;
        this.name = name;
        this.vesselType = vesselType;
        this.dwtCapacity = dwtCapacity;
        this.status = status;
    }

    public Long getId() { return id; }
    public String getImoNumber() { return imoNumber; }
    public void setImoNumber(String imoNumber) { this.imoNumber = imoNumber; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public VesselType getVesselType() { return vesselType; }
    public void setVesselType(VesselType vesselType) { this.vesselType = vesselType; }
    public BigDecimal getDwtCapacity() { return dwtCapacity; }
    public void setDwtCapacity(BigDecimal dwtCapacity) { this.dwtCapacity = dwtCapacity; }
    public VesselStatus getStatus() { return status; }
    public void setStatus(VesselStatus status) { this.status = status; }
}
