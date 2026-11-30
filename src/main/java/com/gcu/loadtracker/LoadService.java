package com.gcu.loadtracker;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

@Service
public class LoadService {

    private static final Logger logger = LoggerFactory.getLogger(LoadService.class);

    private static final String SELECT_LOADS = """
            SELECT id, load_number, origin, destination, status
            FROM driver_loads
            """;

    private static final RowMapper<Load> LOAD_MAPPER = (rs, rowNum) -> new Load(
            rs.getLong("id"),
            rs.getString("load_number"),
            rs.getString("origin"),
            rs.getString("destination"),
            rs.getString("status"));

    private final JdbcTemplate jdbc;

    public LoadService(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Load> findAll() {
        List<Load> loads = jdbc.query(SELECT_LOADS + " ORDER BY id DESC", LOAD_MAPPER);
        logger.info("Loaded {} records from driver_loads", loads.size());
        return loads;
    }

    public Optional<Load> findById(long id) {
        return jdbc.query(SELECT_LOADS + " WHERE id = ?", LOAD_MAPPER, id)
                .stream()
                .findFirst();
    }

    public void create(String loadNumber, String origin, String destination) {
        String sql = """
                INSERT INTO driver_loads (load_number, origin, destination)
                VALUES (?, ?, ?)
                """;

        jdbc.update(sql, loadNumber, origin, destination);
        logger.info("Created load {}", loadNumber);
    }

    public void updateStatus(long id, String status) {
        int rows = jdbc.update(
                "UPDATE driver_loads SET status = ? WHERE id = ?", status, id);

        logger.info("Update status to {} for load ID {} matched {} rows", status, id, rows);
    }

    public void delete(long id) {
        int rows = jdbc.update("DELETE FROM driver_loads WHERE id = ?", id);
        logger.info("Delete for load ID {} removed {} rows", id, rows);
    }
}