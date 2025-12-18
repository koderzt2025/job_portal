package com.jobportal.jobPortalBE.repository;

import com.jobportal.jobPortalBE.modal.Employer.EmployerProfileModal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployerProfileRepository extends JpaRepository<EmployerProfileModal,Long> {
}
