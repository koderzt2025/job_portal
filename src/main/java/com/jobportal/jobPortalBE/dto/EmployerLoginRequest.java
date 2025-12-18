package com.jobportal.jobPortalBE.dto;

import lombok.Data;

@Data
public class EmployerLoginRequest {

    private String email;
    private String password;
}
