package com.itproject.HospitalManagement.entity;

import com.itproject.HospitalManagement.type.BloodGroupTypeEnum;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@ToString
@Getter
@Setter
@Table(
        name = "patient",
        uniqueConstraints = {
//                @UniqueConstraint(name = "unique_patient_email", columnNames = {"email"}),
                @UniqueConstraint(name = "unique_patient_name_dateOfBirth", columnNames = {"name", "dateOfBirth"})
        },
        indexes = {
                @Index(name = "idx_patient_birth_date", columnList = "dateOfBirth")
        }
)
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //@ToString.Exclude
    @Column(nullable = false)
    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(name = "dateOfBirth", updatable = false)
    private LocalDate dateOfBirth;

    private String gender;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDate createdAt;

    @Enumerated(EnumType.STRING)
    private BloodGroupTypeEnum bloodGroup;

    @OneToOne(cascade = {CascadeType.ALL,}, orphanRemoval = true)
    @JoinColumn(name = "patient_insurance_id") // owning side of the relationship as it contains the foreign key and references the primary key of the Insurance entity
    private Insurance insurance;

    @OneToMany(mappedBy = "patient", cascade = {CascadeType.REMOVE}, fetch = FetchType.EAGER, orphanRemoval = true)
    private List<Appointment> appointments = new ArrayList<>();

}
