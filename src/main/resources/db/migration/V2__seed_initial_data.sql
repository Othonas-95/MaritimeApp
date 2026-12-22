-- Seed major maritime ports (UN/LOCODE)
INSERT INTO ports (un_locode, name, country) VALUES
    ('GRPIR', 'Piraeus', 'Greece'),
    ('GRSKG', 'Thessaloniki', 'Greece'),
    ('NLRTM', 'Rotterdam', 'Netherlands'),
    ('SGSIN', 'Singapore', 'Singapore'),
    ('AEJEA', 'Jebel Ali', 'United Arab Emirates')
ON CONFLICT (un_locode) DO NOTHING;

-- Seed sample fleet vessels
INSERT INTO vessels (imo_number, name, vessel_type, dwt_capacity, status) VALUES
    ('9876543', 'MV Aegean Star', 'CONTAINER', 65000.00, 'IN_PORT'),
    ('9123456', 'MT Poseidon', 'TANKER', 110000.00, 'AT_SEA'),
    ('9456789', 'MV Hellas Bulk', 'BULK_CARRIER', 82000.00, 'IN_PORT'),
    ('9334455', 'MV Horizon RoRo', 'RORO', 24000.00, 'MAINTENANCE')
ON CONFLICT (imo_number) DO NOTHING;