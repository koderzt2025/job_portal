package com.jobportal.jobPortalBE.repository;

import com.jobportal.jobPortalBE.modal.JobSeeker.SeekerRegistrationModal;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SeekerRegistrationRepository extends JpaRepository<SeekerRegistrationModal, Long> {

    SeekerRegistrationModal findByEmail(String email);

    SeekerRegistrationModal findByPhone(String phone);
}