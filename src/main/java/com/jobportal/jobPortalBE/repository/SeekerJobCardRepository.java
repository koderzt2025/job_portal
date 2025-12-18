package com.jobportal.jobPortalBE.repository;

import com.jobportal.jobPortalBE.modal.JobSeeker.SeekerJobCardModal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface SeekerJobCardRepository extends JpaRepository<SeekerJobCardModal, Long> {

    @Query("SELECT j FROM SeekerJobCardModal j " +
            "WHERE LOWER(j.jobType) LIKE LOWER(CONCAT('%', :q, '%')) " +
            "OR LOWER(j.company) LIKE LOWER(CONCAT('%', :q, '%')) " +
            "OR LOWER(j.location) LIKE LOWER(CONCAT('%', :q, '%'))")
    List<SeekerJobCardModal> searchFilter(String q);



}
