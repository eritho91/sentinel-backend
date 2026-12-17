package se.iths.erikthorell.sentinelbackend.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "incident")
public class Incident {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String incidentNumber;
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    private IncidentType type;

    @Enumerated(EnumType.STRING)
    private IncidentStatus status;

    @Enumerated(EnumType.STRING)
    private Priority priority;

    @ManyToOne
    private Organization organization;

    @ManyToOne
    private User reportedBy;

    @ManyToOne
    private User assignedHandler;
    private LocalDateTime createdAt;
    private LocalDateTime closedAt;

    @Column(columnDefinition = "TEXT")
    private String resolution;
}
