package com.jobportal.jobPortalBE.service;

import com.jobportal.jobPortalBE.modal.Employer.EmployerRegistrationModal;
import com.jobportal.jobPortalBE.repository.EmployerRegistrationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmployerRegistrationService {

    private final EmployerRegistrationRepository employerRegistrationRepository;
    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);


    // ----------- Registration -----------
    public String register(EmployerRegistrationModal employerRegistrationModal) {

        // Check if email already exists
        if (employerRegistrationRepository.findByEmail(employerRegistrationModal.getEmail()) != null) {
            return "Email already exists!";
        }

        //check for mobile number
        if(employerRegistrationRepository.findByphone(employerRegistrationModal.getPhone()) !=null)
        {
            return "Phone number already registered";
        }

        employerRegistrationModal.setPassword(encoder.encode(employerRegistrationModal.getPassword()));
        employerRegistrationRepository.save(employerRegistrationModal);



        return "Registration successful!";
    }

    // ----------- Login -----------
    public String login(String email, String password) {
        System.out.println("inside login employerregistrationservice");
        EmployerRegistrationModal employer = employerRegistrationRepository.findByEmail(email);
        if (employer == null) {
            return "Invalid email!";
        }
        //System.out.println("is password matched: "+ employer.getPassword().equals(password));
       // if (!employer.getPassword().equals(password)) {
            if (!encoder.matches(password, employer.getPassword()))
        {
            return "Invalid password!";
        }

        return "Login successful!";
    }


}
