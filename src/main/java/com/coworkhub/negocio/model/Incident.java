package com.coworkhub.negocio.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "incidents",
    uniqueConstraints = @UniqueConstraint(
        name = "uk_incidents_reserva",
        columnNames = "reserva_id"
    ))
public class Incident {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "reserva_id", nullable = false)
    private Reserva reserva;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private IncidentType type;

    @Column(nullable = false, length = 500)
    private String description;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    protected Incident() {}

    public Incident(Reserva reserva, IncidentType type,
                    String description, LocalDateTime createdAt) {
        this.reserva = reserva;
        this.type = type;
        this.description = description;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }
}
