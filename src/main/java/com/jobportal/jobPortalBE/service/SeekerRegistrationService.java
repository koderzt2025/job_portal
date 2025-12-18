package com.jobportal.jobPortalBE.service;

import com.jobportal.jobPortalBE.modal.JobSeeker.SeekerRegistrationModal;
import com.jobportal.jobPortalBE.repository.SeekerRegistrationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;



@Service
public class SeekerRegistrationService
{

    @Autowired
    private SeekerRegistrationRepository seekerRegistrationRepository;
    private BCryptPasswordEncoder encoder=new BCryptPasswordEncoder(12);

    // Registration
    public String registerJobSeeker(SeekerRegistrationModal seekerRegistrationModal)

    {
        if (seekerRegistrationRepository.findByEmail(seekerRegistrationModal.getEmail()) != null)
        {
            return "Email already registered!";
        } else if (seekerRegistrationRepository.findByPhone(seekerRegistrationModal.getPhone()) != null)
        {
            return "Mobile Number already registered!";
        } else
        {
            seekerRegistrationModal.setPassword(encoder.encode(seekerRegistrationModal.getPassword()));
             seekerRegistrationRepository.save(seekerRegistrationModal);//save(seekerRegistrationModal);

//            seekerRegistrationRepository.save(seekerRegistrationModal);
           return "Registration successful!"; //sandeep : this should get popped up at console

        }
    }

    // Login
    public String login(String email, String password) {
        SeekerRegistrationModal seekerRegistrationModal = seekerRegistrationRepository.findByEmail(email);

        if (seekerRegistrationModal == null) {
            return "User not found!";
        }

        if (!seekerRegistrationModal.getPassword().equals(password)) {
            return "Invalid password!";
        }

        return "Login successful!";
    }
}