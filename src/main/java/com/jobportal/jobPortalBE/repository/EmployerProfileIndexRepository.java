package com.jobportal.jobPortalBE.repository;

import com.jobportal.jobPortalBE.modal.Employer.EmployerProfileIndex;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

public interface EmployerProfileIndexRepository extends ElasticsearchRepository<EmployerProfileIndex, Long> {
}
