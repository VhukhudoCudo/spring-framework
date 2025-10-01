package dev.danvega.runners.run;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;
import org.springframework.util.Assert;

import java.util.List;
import java.util.Optional;

@Repository
public class RunRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(RunRepository.class);
    private final JdbcClient jdbcClient;

    public RunRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    public List<Run> findAll() {
        return jdbcClient.sql("SELECT * FROM runners") // Assuming table name is runners
                .query(Run.class)
                .list();
    }

    public void update(Run run, Integer id) {
        int updated = jdbcClient.sql("""
                UPDATE runners
                SET title = ?, started_on = ?, completed_on = ?, miles = ?, location = ?
                WHERE id = ?
                """)
                .params(List.of(
                        run.getTitle(),
                        run.getStartedOn(),
                        run.getCompletedOn(),
                        run.getMiles(),
                        run.getLocation().toString(),
                        id
                ))
                .update();

        Assert.state(updated == 1, "Failed to update run: " + run.getTitle());
    }

    public void delete(Integer id) {
        int updated = jdbcClient.sql("DELETE FROM runners WHERE id = :id")
                .param("id", id)
                .update();

        Assert.state(updated == 1, "Failed to delete run: " + id);
    }

    public int count() {
        return jdbcClient.sql("SELECT COUNT(*) FROM runners")
                .query(Integer.class)
                .single();
    }

    public void saveAll(List<Run> runs) {
        runs.forEach(this::create);
    }

    public Optional<Run> findById(Integer id) {
        return jdbcClient.sql("""
                SELECT id, title, started_on, completed_on, miles, location
                FROM runners
                WHERE id = :id
                """)
                .param("id", id)
                .query(Run.class)
                .optional();
    }

    public void create(Run run) {
        jdbcClient.sql("""
                INSERT INTO runners (id, title, started_on, completed_on, miles, location)
                VALUES (?, ?, ?, ?, ?, ?)
                """)
                .params(List.of(
                        run.getId(),
                        run.getTitle(),
                        run.getStartedOn(),
                        run.getCompletedOn(),
                        run.getMiles(),
                        run.getLocation().toString()
                ))
                .update();
    }

    public List<Run> findByLocation(String location) {
        return jdbcClient.sql("SELECT * FROM runners WHERE location = :location")
                .param("location", location)
                .query(Run.class)
                .list();
    }
}
