package com.jobportal.jobPortalBE.modal;

import com.jobportal.jobPortalBE.modal.Employer.EmployerRegistrationModal;
import com.jobportal.jobPortalBE.modal.JobSeeker.SeekerRegistrationModal;
import jakarta.annotation.Nullable;
//import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;
import java.util.Optional;

public class UserPrincipal implements UserDetails {
    private SeekerRegistrationModal seekerRegistrationModal;
    private EmployerRegistrationModal employerRegistrationModal;

    public UserPrincipal(SeekerRegistrationModal seekerRegistrationModal) //seeker
    {
        System.out.println("inside Userprinciple - seeker: user principle");
        this.seekerRegistrationModal=seekerRegistrationModal;
    }

    public UserPrincipal(EmployerRegistrationModal employerRegistrationModal) //employer
    {
        System.out.println("inside Userprinciple -employer: user principle");
        this.employerRegistrationModal=employerRegistrationModal;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        System.out.println("inside collection : user principle : revisit the code!!");
        if(seekerRegistrationModal!=null)
        {
        return Collections.singleton(new SimpleGrantedAuthority("seeker"));
        }
        else {
            return Collections.singleton(new SimpleGrantedAuthority("employer"));
        }
    }

    @Override   //watch nullable here
    public @Nullable String getPassword() {
        System.out.println("inside get password: userprinciple");

        if (seekerRegistrationModal != null && seekerRegistrationModal.getPassword() != null) {
            return seekerRegistrationModal.getPassword();
        } else if (employerRegistrationModal != null) {
            System.out.println("inside get password-elsecondn: userprinciple");
            return employerRegistrationModal.getPassword();
        }
        return null;
    } //seeker

    @Override
    public String getUsername() {
        System.out.println("inside getusername: userprinciple");
        //return seekerRegistrationModal.getEmail();
        if((seekerRegistrationModal!=null)&&(seekerRegistrationModal.getEmail()!=null)) {
            return seekerRegistrationModal.getEmail();
        }
        else if((employerRegistrationModal!=null)&&(employerRegistrationModal.getEmail()!=null)) {
            return employerRegistrationModal.getEmail();
        }
        return null;
    } //seeker

    @Override
    public boolean isAccountNonExpired() {
        //return UserDetails.super.isAccountNonExpired();
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return UserDetails.super.isAccountNonLocked();
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return UserDetails.super.isCredentialsNonExpired();
    }

    @Override
    public boolean isEnabled() {
        return UserDetails.super.isEnabled();
    }
}
