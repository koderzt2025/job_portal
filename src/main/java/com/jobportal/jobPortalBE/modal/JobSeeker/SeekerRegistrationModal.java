package com.jobportal.jobPortalBE.modal.JobSeeker;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
// Old Table  Name -> job_seekers
//QUERY->  rename  table job_seekers to seeker_registration;
@Table(name = "seeker_registration")
public class SeekerRegistrationModal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long seeker_reg_id;

    @NotNull(message="Please enter your Name")
    private String firstName;
    @NotNull(message="Please enter your Name")
    private String lastName; //it was full name earlier
    @NotNull(message="Please enter your emailID")
    private String email;
    @NotNull(message="Please enter password")
    private String password;
    @NotNull(message="Please enter phone number")
    private String phone;

    //To be implemented in  profile as well  if needed
    //Hard code form front end
    private String userType;

    //Add below details  in profile only
    private String location;
    private String skills;
    private String experience;


    @OneToOne(mappedBy = "seekerRegistration", cascade = CascadeType.ALL)
    @JsonManagedReference
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private SeekerProfileModal profile;


}
//http://localhost:8080/seeker/login
//http://localhost:8080/seekers/register
//{
//        "firstName": "amol",
//        "lastName" : "Bonde",
//        "email": "amol@gmail.com",
//        "password": "amol123",
//        "phone": "9876543210",
//        "location": "pune",
//        "skills": "java,spring boot, react",
//        "experience": "2"
//     }