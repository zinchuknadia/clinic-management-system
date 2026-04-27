package com.lpnu.MedicalClinic.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Clinic {
    @Id
    @GeneratedValue
    private Long id;
    private String name;
    private String address;

    @ManyToMany(fetch = FetchType.LAZY)
    private List<Doctor> doctors;
}
