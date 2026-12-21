CREATE TABLE IF NOT EXISTS driver_loads (
    id BIGINT NOT NULL AUTO_INCREMENT,
    load_number VARCHAR(30) NOT NULL,
    origin VARCHAR(100) NOT NULL,
    destination VARCHAR(100) NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'Scheduled',
    PRIMARY KEY (id),
    UNIQUE KEY (load_number)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;