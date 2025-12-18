package com.jobportal.jobPortalBE.modal.Employer;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity
@Data
@Table(name = "employer_registration")
public class EmployerRegistrationModal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    //@Column(name = "employer_reg_id")
    private Long employer_reg_id;
    private String firstName;
    private String lastName;

    @Column(unique = true)
    private String email; /*with company email only */
    private String password;
    private String phone;
    private boolean agreeToTerms;
//    private String adHoc;

    //Hard code from front end employer
    private String userType;


    @CreationTimestamp
    @Column(updatable = false, nullable = false)
    private Instant createdAt;

    // One-to-One reverse side
    @OneToOne(mappedBy = "employerRegistration", cascade = CascadeType.ALL)
    @JsonManagedReference
    @ToString.Exclude
    @EqualsAndHashCode.Exclude

    private EmployerProfileModal employerProfile;
}
 /* below data to be sent to profile table , as its mandatory in FE
    private String companyName,
    private String companyWebsite,
    private String industryType,
    companySize,
    private String companyDescription,
    logo,
    establishedYear,
    gstNumber: ''
*/


