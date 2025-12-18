package com.jobportal.jobPortalBE.dto;

import lombok.Data;

@Data
public class EmployerRegistrationRequest {

    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String confirmPassword;
    private String phone;
    private boolean agreeToTerms;
}
