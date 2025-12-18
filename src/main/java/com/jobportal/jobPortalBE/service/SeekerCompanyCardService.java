package com.jobportal.jobPortalBE.service;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch.core.SearchRequest;
import com.jobportal.jobPortalBE.modal.Employer.EmployerProfileIndex;
import com.jobportal.jobPortalBE.modal.Employer.EmployerProfileModal;
import com.jobportal.jobPortalBE.repository.EmployerProfileIndexRepository;
import com.jobportal.jobPortalBE.repository.EmployerProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SeekerCompanyCardService {

    private final EmployerProfileRepository employerProfileRepository;
    private final EmployerProfileIndexRepository employerProfileIndexRepository;
    private final ElasticsearchClient esClient;


    // Used by EmployerProfileService to sync ES
    public void indexCompanyDirect(EmployerProfileModal c) {
        indexCompanyToES(c);
    }


    // Get all companies
    public List<EmployerProfileModal> getAll() {
        return employerProfileRepository.findAll();
    }


    // SEARCH LOGIC
    public List<Long> searchCompaniesES(String query) {
        if (query == null || query.isBlank()) return List.of();

        String[] terms = query.toLowerCase().split("\\s+");

        try {
            SearchRequest request = SearchRequest.of(s -> s
                    .index("company_index")
                    .query(q -> q.bool(b -> {
                        for (String term : terms) {
                            b.must(m -> m.multiMatch(mm -> mm
                                    .query(term)
                                    .fields("name", "industry", "location", "description")
                                    .fuzziness("AUTO")
                            ));
                        }
                        return b;
                    })));

            return esClient.search(request, EmployerProfileIndex.class)
                    .hits().hits()
                    .stream()
                    .map(hit -> hit.source().getId())
                    .toList();

        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        }
    }


    // Search  Filter Combine
    public List<EmployerProfileModal> searchFilterCompanies(
            String q,
            String companyName,
            String city,
            String industry
    ) {

        List<EmployerProfileModal> companies = employerProfileRepository.findAll();

        List<Long> matchedIds = (q == null || q.isBlank())
                ? null
                : searchCompaniesES(q);

        return companies.stream()
                .filter(c -> matchedIds == null || matchedIds.contains(c.getEmployer_reg_id()))
                .filter(c -> companyName == null || companyName.isBlank() ||
                        c.getCompanyName().toLowerCase().contains(companyName.toLowerCase()))
                .filter(c -> city == null || city.isBlank() ||
                        c.getCity().equalsIgnoreCase(city))
                .filter(c -> industry == null || industry.isBlank() ||
                        c.getIndustry().equalsIgnoreCase(industry))
                .toList();
    }


    // --- INDEX ---
    private void indexCompanyToES(EmployerProfileModal c) {
        EmployerProfileIndex index = mapToIndex(c);
        employerProfileIndexRepository.save(index);
    }


    private EmployerProfileIndex mapToIndex(EmployerProfileModal c) {
        EmployerProfileIndex index = new EmployerProfileIndex();
        index.setId(c.getEmployer_reg_id());
        index.setCompanyName(c.getCompanyName());
        index.setLogo(c.getLogo());
        index.setCompanyDescription(c.getCompanyDescription());
        index.setCompanyWebsite(c.getCompanyWebsite());
        index.setCompanySize(c.getCompanySize());
        index.setIndustry(c.getIndustry());
        index.setAddress(c.getAddress());
        index.setCity(c.getCity());
        index.setState(c.getState());
        index.setZipCode(c.getZipCode());
        index.setPhone(c.getPhone());
        index.setEmail(c.getEmail());
        index.setContactPerson(c.getContactPerson());
        index.setDesignation(c.getDesignation());
        index.setFoundedYear(c.getFoundedYear());
        index.setOpenJobs(c.getOpenJobs());
        index.setBenefits(c.getBenefits());
        return index;
    }
}
