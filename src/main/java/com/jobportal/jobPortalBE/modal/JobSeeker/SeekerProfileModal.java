package com.jobportal.jobPortalBE.modal.JobSeeker;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "seeker_profile")
public class SeekerProfileModal {



    @Id
    private Long seeker_reg_id;   // same as seeker_registration.id

    // PERSONAL
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String dateOfBirth;
    private String gender;
    private String maritalStatus;
    private Boolean differentlyAbled = false;
    private Boolean careerBreak = false;
    private String permanentAddress;
    private String currentAddress;
    private String pincode;
    private String city;
    private String state;
    //private String category;

    // EMPLOYMENT
    private String currentEmployment;
    private String designation;
    private String organization;
    private String currentCTC;
    private String workExperience;
    private Boolean isCurrentlyEmployed = true;
    private String noticePeriod;



    //Education
    private String  highestEducation;
    private String educationDetails; //
    private String  certifications;
    private String  skills;

    //Preferences
    private String preferredLocations;
    private String expectedCTC ;
    private String  jobType;
    private String preferredShift;
    private String expectedJobType;

    @OneToOne
    @MapsId   // IMPORTANT: shares the same id
    @JoinColumn(name = "seeker_reg_id")   // foreign key = PK
    @JsonBackReference
    private SeekerRegistrationModal seekerRegistration;


}
