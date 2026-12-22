package com.aegeanops.maritime_fleet_api.entity;

import com.aegeanops.maritime_fleet_api.entity.enums.VoyageStatus;
import jakarta.persistence.*;
import java.time.OffsetDateTime;

@Entity
@Table(name = "voyages")
public class Voyage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "voyage_code", nullable = false, unique = true, length = 50)
    private String voyageCode;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "vessel_id", nullable = false)
    private Vessel vessel;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "origin_port_id", nullable = false)
    private Port originPort;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "destination_port_id", nullable = false)
    private Port destinationPort;

    @Column(name = "departure_time", nullable = false)
    private OffsetDateTime departureTime;

    @Column(name = "estimated_arrival_time", nullable = false)
    private OffsetDateTime estimatedArrivalTime;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private VoyageStatus status;

    public Voyage() {}

    public Voyage(String voyageCode, Vessel vessel, Port originPort, Port destinationPort,
                  OffsetDateTime departureTime, OffsetDateTime estimatedArrivalTime, VoyageStatus status) {
        this.voyageCode = voyageCode;
        this.vessel = vessel;
        this.originPort = originPort;
        this.destinationPort = destinationPort;
        this.departureTime = departureTime;
        this.estimatedArrivalTime = estimatedArrivalTime;
        this.status = status;
    }

    public Long getId() { return id; }
    public String getVoyageCode() { return voyageCode; }
    public void setVoyageCode(String voyageCode) { this.voyageCode = voyageCode; }
    public Vessel getVessel() { return vessel; }
    public void setVessel(Vessel vessel) { this.vessel = vessel; }
    public Port getOriginPort() { return originPort; }
    public void setOriginPort(Port originPort) { this.originPort = originPort; }
    public Port getDestinationPort() { return destinationPort; }
    public void setDestinationPort(Port destinationPort) { this.destinationPort = destinationPort; }
    public OffsetDateTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(OffsetDateTime departureTime) { this.departureTime = departureTime; }
    public OffsetDateTime getEstimatedArrivalTime() { return estimatedArrivalTime; }
    public void setEstimatedArrivalTime(OffsetDateTime estimatedArrivalTime) { this.estimatedArrivalTime = estimatedArrivalTime; }
    public VoyageStatus getStatus() { return status; }
    public void setStatus(VoyageStatus status) { this.status = status; }
}
