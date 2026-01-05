package com.dabs.agendaai.Domain;

import jakarta.persistence.*;
import lombok.Getter;

@Getter
@Entity
@Table(name = "patient")
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "patientId")
    private Integer patientId;

    private String name;
    private String surname;
    private String phoneNumber;
}
