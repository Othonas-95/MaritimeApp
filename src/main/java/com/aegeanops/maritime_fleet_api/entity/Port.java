package com.aegeanops.maritime_fleet_api.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "ports")
public class Port {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "un_locode", nullable = false, unique = true, length = 5)
    private String unLocode;

    @Column(nullable = false, length = 150)
    private String name;

    @Column(nullable = false, length = 100)
    private String country;

    public Port() {}

    public Port(String unLocode, String name, String country) {
        this.unLocode = unLocode;
        this.name = name;
        this.country = country;
    }

    public Long getId() { return id; }
    public String getUnLocode() { return unLocode; }
    public void setUnLocode(String unLocode) { this.unLocode = unLocode; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
}
