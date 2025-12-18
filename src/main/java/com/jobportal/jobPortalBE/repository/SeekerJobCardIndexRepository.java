package com.jobportal.jobPortalBE.repository;

import com.jobportal.jobPortalBE.modal.JobSeeker.SeekerJobCardIndex;
import org.springframework.context.annotation.Profile;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SeekerJobCardIndexRepository extends ElasticsearchRepository<SeekerJobCardIndex, String> {

    // Custom method not needed if we use ES client, but you can keep simple findByTitle for fallback
    List<SeekerJobCardIndex> findByTitleContainingIgnoreCase(String title);
}
