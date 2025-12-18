package com.jobportal.jobPortalBE.controller;

import com.jobportal.jobPortalBE.modal.Employer.EmployerRegistrationModal;
import com.jobportal.jobPortalBE.modal.JobSeeker.SeekerRegistrationModal;
import com.jobportal.jobPortalBE.repository.EmployerRegistrationRepository;
import com.jobportal.jobPortalBE.repository.SeekerRegistrationRepository;
import com.jobportal.jobPortalBE.service.JwtService;
import com.jobportal.jobPortalBE.service.SeekerRegistrationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController

@RequestMapping("/seeker")
@CrossOrigin("*") // allow frontend calls (React, etc.)
@RequiredArgsConstructor
public class SeekerRegistrationController
{

    private final SeekerRegistrationService seekerRegistrationService;
    private final SeekerRegistrationRepository seekerRegistrationRepository;

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    // Register API

    @PostMapping("/register")
    public String registerJobSeeker(@Valid @RequestBody SeekerRegistrationModal seekerRegistrationModal) {
        return seekerRegistrationService.registerJobSeeker(seekerRegistrationModal);
    }

    // Login API
    @PostMapping("/login")
    public ResponseEntity<Map<String,String>> loginJobSeeker(@RequestBody SeekerRegistrationModal seekerRegistrationModal)
    {
        // check if email belongs to an employer
        //employer can not login as seeker
       SeekerRegistrationModal seeker = seekerRegistrationRepository.findByEmail(seekerRegistrationModal.getEmail());
        System.out.println("in controller:" +seeker);
        if (seeker == null) {
            return ResponseEntity.status(401)
                    .body(Map.of("error", "You are not registered as an seeker"));
        }

        Authentication authentication = authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(seekerRegistrationModal.getEmail(),seekerRegistrationModal.getPassword()));
        if(authentication.isAuthenticated()) {
            String token = jwtService.generateToken(seekerRegistrationModal.getEmail(), "SEEKER", true);
            Map<String, String> response = new HashMap<>();
            response.put("token", token);

            return ResponseEntity.ok(response);
        }
        else return ResponseEntity.internalServerError().build();

        //        return seekerRegistrationService
//                .login(seekerRegistrationModal.getEmail(),
//                    seekerRegistrationModal.getPassword());
    }


}

//json format  http://localhost:8081/seeker/register
//{
//        "firstName": "kartik",
//        "lastName":"mundhe",
//        "email": "kartik@gmail.com",
//        "password": "4646456",
//        "phone": "7845123459",
//        "location": "pune",
//        "skills": "java,spring boot, react",
//        "experience": "2"
////        }