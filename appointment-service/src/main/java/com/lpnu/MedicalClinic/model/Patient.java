package com.lpnu.MedicalClinic.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Patient {
    @Id
    @GeneratedValue
    private Long id;

    private String name;

    private int age;

    @Column(unique = true)
    private String email;

    private String phone;
}
