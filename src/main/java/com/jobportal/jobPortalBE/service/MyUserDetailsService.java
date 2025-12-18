package com.jobportal.jobPortalBE.service;

import com.jobportal.jobPortalBE.modal.Employer.EmployerRegistrationModal;
import com.jobportal.jobPortalBE.modal.JobSeeker.SeekerRegistrationModal;
import com.jobportal.jobPortalBE.modal.UserPrincipal;
import com.jobportal.jobPortalBE.repository.EmployerRegistrationRepository;
import com.jobportal.jobPortalBE.repository.SeekerRegistrationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    SeekerRegistrationRepository seekerRegistrationRepository; //we can add authority column in table as well

    @Autowired
    EmployerRegistrationRepository employerRegistrationRepository;

    @Override
    //here user name is email actually
    //called from :
    //calling to :seeker
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException
    {
        System.out.println("inside loadbyusername: myuserdetailsservice" + employerRegistrationRepository.findAll());

        SeekerRegistrationModal seekerregistrationmodal = seekerRegistrationRepository.findByEmail(email);
        if (!(seekerregistrationmodal==null))
        {
            System.out.println("inside loadbyusername-seeker: myuserdetailsservice");
            return new UserPrincipal(seekerregistrationmodal);
        }

        EmployerRegistrationModal employerRegistrationModal = employerRegistrationRepository.findByEmail(email);
       if(!(employerRegistrationModal==null))
       {
           System.out.println("inside loadbyusername-employer: myuserdetailsservice");//delete later
           return new UserPrincipal(employerRegistrationModal);

       }

        throw new UsernameNotFoundException("User not found");
    }
}
