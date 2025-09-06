package com.codeByAtharva.HospitalManagement.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "patient_table",
        uniqueConstraints ={
                @UniqueConstraint(name="unique_patient_email",columnNames={"email"}),
                @UniqueConstraint(name = "unique_patient_name_birthdate",columnNames = {"name","birthdate"})

        },
        indexes = {
                @Index(name="idx-patient_birth_date",columnList="birthDate")
        }

)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false,length = 40)
    private String name;

    @Column(name = "birth_date", nullable = false)
    private LocalDate birthDate; // ✅ Use LocalDate for DATE column

    @Column(name = "gender", nullable = false)
    private String gender;

    @CreationTimestamp
    @Column
    private LocalDateTime createdAt;

    @Override
    public String toString() {
        return "Patient{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", gender='" + gender + '\'' +
                ", birthDate=" + birthDate +
                '}';
    }
}