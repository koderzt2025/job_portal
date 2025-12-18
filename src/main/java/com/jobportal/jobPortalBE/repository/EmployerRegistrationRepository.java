package com.jobportal.jobPortalBE.repository;

import com.jobportal.jobPortalBE.modal.Employer.EmployerRegistrationModal;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EmployerRegistrationRepository extends JpaRepository<EmployerRegistrationModal,Long> {
EmployerRegistrationModal findByEmail(String email);
EmployerRegistrationModal findByphone(String phone);
}
