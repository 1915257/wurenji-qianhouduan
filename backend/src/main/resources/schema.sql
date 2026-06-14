CREATE TABLE IF NOT EXISTS drone (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    model_name VARCHAR(100) NOT NULL,
    serial_number VARCHAR(50) NOT NULL UNIQUE,
    manufacturer VARCHAR(100),
    weight DOUBLE,
    max_flight_time DOUBLE,
    max_altitude DOUBLE,
    max_speed DOUBLE,
    camera_resolution VARCHAR(50),
    battery_capacity INTEGER,
    status VARCHAR(20) DEFAULT 'available',
    description TEXT,
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);