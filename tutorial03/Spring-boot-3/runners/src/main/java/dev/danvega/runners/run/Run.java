package dev.danvega.runners.run;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "runners")
public class Run {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty
    private String title;

    @NotNull
    private LocalDateTime startedOn;

    @NotNull
    private LocalDateTime completedOn;

    @Positive
    private Integer miles;

    @Enumerated(EnumType.STRING)
    @NotNull
    private Location location;

    public Run() {
    }

    // Getters and setters here

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public LocalDateTime getStartedOn() { return startedOn; }
    public void setStartedOn(LocalDateTime startedOn) { this.startedOn = startedOn; }

    public LocalDateTime getCompletedOn() { return completedOn; }
    public void setCompletedOn(LocalDateTime completedOn) { this.completedOn = completedOn; }

    public Integer getMiles() { return miles; }
    public void setMiles(Integer miles) { this.miles = miles; }

    public Location getLocation() { return location; }
    public void setLocation(Location location) { this.location = location; }
}
