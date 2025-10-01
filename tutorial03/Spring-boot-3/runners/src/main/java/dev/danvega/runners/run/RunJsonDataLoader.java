package dev.danvega.runners.run;   // use the same base package as the rest of your app

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStream;

/**
 * Loads sample run data from <code>src/main/resources/data/runs.json</code>
 * into the in‑memory H2 database the first time the application starts.
 */
@Component
public class RunJsonDataLoader implements CommandLineRunner {

    private static final Logger LOG = LoggerFactory.getLogger(RunJsonDataLoader.class);

    private final ObjectMapper objectMapper;
    private final RunRepository runRepository;

    public RunJsonDataLoader(ObjectMapper objectMapper, RunRepository runRepository) {
        this.objectMapper = objectMapper;
        this.runRepository = runRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (runRepository.count() == 0) {
            try (InputStream inputStream =
                         TypeReference.class.getResourceAsStream("/data/runs.json")) {

                Runs allRuns = objectMapper.readValue(inputStream, Runs.class);
                LOG.info("Loading {} runs from JSON file.", allRuns.runs().size());
                runRepository.saveAll(allRuns.runs());

            } catch (IOException e) {
                throw new RuntimeException("Failed to read /data/runs.json", e);
            }
        } else {
            LOG.info("Database already contains runs; skipping JSON import.");
        }
    }
}
