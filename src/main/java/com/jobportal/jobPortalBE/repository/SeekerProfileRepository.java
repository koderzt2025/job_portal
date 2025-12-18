package com.jobportal.jobPortalBE.repository;

import com.jobportal.jobPortalBE.modal.JobSeeker.SeekerProfileModal;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SeekerProfileRepository extends JpaRepository<SeekerProfileModal, Long> {



//    Optional<SeekerProfileModal> findBySeekerRegistration_Id(Long registrationId);
//    Optional<SeekerProfileModal> findBySeeker_reg_id(long regId);

      Optional<SeekerProfileModal> findById(long regId);

}

