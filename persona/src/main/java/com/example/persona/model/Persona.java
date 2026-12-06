package com.example.persona.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.Data;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"edificio_id", "rut"}))
public class Persona {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long personaId;
    
    @Column(nullable = false)
    private String nomPersona;

    @Column(nullable = false, length = 9)
    private String rut;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Estado estado;

    @Column(nullable = false)
    private String hora;

    private boolean visitante;

    @Column(name = "edificio_id", nullable = false)
    private String edificioId;
}
