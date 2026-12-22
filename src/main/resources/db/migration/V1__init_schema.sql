-- 1. Users Table (for Spring Security & RBAC)
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    email VARCHAR(255) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    full_name VARCHAR(150) NOT NULL,
    role VARCHAR(50) NOT NULL CHECK (role IN ('ADMIN', 'FLEET_MANAGER', 'PORT_AGENT')),
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- 2. Ports Table
CREATE TABLE ports (
    id BIGSERIAL PRIMARY KEY,
    un_locode VARCHAR(5) NOT NULL UNIQUE, -- e.g., GRPIR (Piraeus), NLRTM (Rotterdam)
    name VARCHAR(150) NOT NULL,
    country VARCHAR(100) NOT NULL
);

-- 3. Vessels Table
CREATE TABLE vessels (
    id BIGSERIAL PRIMARY KEY,
    imo_number VARCHAR(7) NOT NULL UNIQUE, -- Standard 7-digit IMO ship ID
    name VARCHAR(150) NOT NULL,
    vessel_type VARCHAR(50) NOT NULL CHECK (vessel_type IN ('CONTAINER', 'BULK_CARRIER', 'TANKER', 'RORO')),
    dwt_capacity NUMERIC(12, 2) NOT NULL CHECK (dwt_capacity > 0), -- Deadweight tonnage
    status VARCHAR(50) NOT NULL CHECK (status IN ('IN_PORT', 'AT_SEA', 'MAINTENANCE')),
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- 4. Voyages Table
CREATE TABLE voyages (
    id BIGSERIAL PRIMARY KEY,
    voyage_code VARCHAR(50) NOT NULL UNIQUE, -- e.g., VOY-2026-001
    vessel_id BIGINT NOT NULL REFERENCES vessels(id),
    origin_port_id BIGINT NOT NULL REFERENCES ports(id),
    destination_port_id BIGINT NOT NULL REFERENCES ports(id),
    departure_time TIMESTAMP WITH TIME ZONE NOT NULL,
    estimated_arrival_time TIMESTAMP WITH TIME ZONE NOT NULL,
    actual_arrival_time TIMESTAMP WITH TIME ZONE,
    status VARCHAR(50) NOT NULL CHECK (status IN ('SCHEDULED', 'IN_TRANSIT', 'COMPLETED', 'CANCELLED')),
    CONSTRAINT chk_different_ports CHECK (origin_port_id <> destination_port_id),
    CONSTRAINT chk_valid_times CHECK (estimated_arrival_time > departure_time)
);

-- 5. Cargos Table
CREATE TABLE cargos (
    id BIGSERIAL PRIMARY KEY,
    voyage_id BIGINT NOT NULL REFERENCES voyages(id) ON DELETE CASCADE,
    tracking_number VARCHAR(50) NOT NULL UNIQUE,
    description VARCHAR(255) NOT NULL,
    weight_tons NUMERIC(10, 2) NOT NULL CHECK (weight_tons > 0),
    cargo_type VARCHAR(50) NOT NULL CHECK (cargo_type IN ('CONTAINERS', 'DRY_BULK', 'LIQUID_BULK', 'VEHICLES'))
);

-- Indexes for common query patterns
CREATE INDEX idx_voyages_vessel_id ON voyages(vessel_id);
CREATE INDEX idx_voyages_status ON voyages(status);
CREATE INDEX idx_cargos_voyage_id ON cargos(voyage_id);