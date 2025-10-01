CREATE TABLE IF NOT EXISTS runners (
                                    id SERIAL PRIMARY KEY,
                                    title VARCHAR(250) NOT NULL,
                                    started_on TIMESTAMP NOT NULL,
                                    completed_on TIMESTAMP NOT NULL,
                                    miles INT NOT NULL,
                                    location VARCHAR(10) NOT NULL
);
