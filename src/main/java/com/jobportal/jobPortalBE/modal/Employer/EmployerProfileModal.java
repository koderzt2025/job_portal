package com.jobportal.jobPortalBE.modal.Employer;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.Date;

@Entity
@Data
@Table(name = "employer_profile")
public class EmployerProfileModal {

    @Id
    private Long employer_reg_id;   // will be same as employer registration ID

//    private String fullName;
    @Lob
    private String logo;
    private String companyName;
    @Column(columnDefinition = "TEXT")
    private String companyDescription;
    private String companyWebsite;
    private int companySize;
    private String industry;
    private String address;
    private String city;
    private String state;
    private int zipCode;
    private String phone;
    private String email;
    private String contactPerson;
    private String designation;
    private Date foundedYear;
    private int openJobs;//logic has to implement
    private String benefits;

    @OneToOne
    @MapsId   // PK = FK
    @JoinColumn(name = "employer_reg_id") // SAME COLUMN!

    @JsonBackReference
    @ToString.Exclude   // 🔑 prevents recursion
    @EqualsAndHashCode.Exclude
    private EmployerRegistrationModal employerRegistration;
}

//  @Lob
//   private String logo;
//   private Date foundedYear;
//   private String employees;
//   private String openJobs;
//   private String benefits;
//   private double rating;

