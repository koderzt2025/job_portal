package com.jobportal.jobPortalBE.controller;

import com.jobportal.jobPortalBE.modal.Employer.EmployerRegistrationModal;
import com.jobportal.jobPortalBE.repository.EmployerRegistrationRepository;
import com.jobportal.jobPortalBE.service.EmployerRegistrationService;
import com.jobportal.jobPortalBE.service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;


@RestController
@RequestMapping("/employer")
@RequiredArgsConstructor
public class EmployerRegistrationController {

    private final EmployerRegistrationService employerService;
    private final EmployerRegistrationRepository employerRegistrationRepository;

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    @PostMapping("/register")
    public String register(@RequestBody EmployerRegistrationModal employerRegistrationModal) {
        return employerService.register(employerRegistrationModal);
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody EmployerRegistrationModal employerRegistrationModal)
    {
        // Step 1: check if email belongs to an employer only give permission for employer not seeker
        //seeker can not login as a employer
        EmployerRegistrationModal employer = employerRegistrationRepository.findByEmail(employerRegistrationModal.getEmail());
        if (employer == null) {
           return ResponseEntity.status(401)
                   .body(Map.of("error", "You are not registered as an employer"));
        }

        System.out.println("got into login : "+ employerRegistrationModal.getEmail()+"  "+employerRegistrationModal.getPassword());//delete later

        Authentication authentication = authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(employerRegistrationModal.getEmail(),employerRegistrationModal.getPassword()));
        System.out.println("checking for authentication ");
        if(authentication.isAuthenticated())
        {
            String token =  jwtService.generateToken(employerRegistrationModal.getEmail(), "EMPLOYER", true); //we should do changes here first ,if any changes required in token fields
            Map<String, String> response = new HashMap<>();
            response.put("token",token);
            return ResponseEntity.ok(response);
        }
        else
        {
            return ResponseEntity.internalServerError().build();
        }

//        return employerService.login(email, password);
    }
}
//{ http://localhost:8081/employer/register
//        "firstName": "Kartik",
//        "lastName": "Mundhe",
//        "email": "kartik@test.com",
//        "password": "123456",
//        "confirmPassword": "123456",
//        "phone": "9999999999",
//        "agreeToTerms": true
//        }

//

//        return employerService.login(email, password);


