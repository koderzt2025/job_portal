package com.jobportal.jobPortalBE.service;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch.core.SearchRequest;
import com.jobportal.jobPortalBE.modal.JobSeeker.SeekerJobCardIndex;
import com.jobportal.jobPortalBE.modal.JobSeeker.SeekerJobCardModal;
import com.jobportal.jobPortalBE.modal.JobSeeker.SeekerProfileModal;
import com.jobportal.jobPortalBE.repository.SeekerJobCardIndexRepository;
import com.jobportal.jobPortalBE.repository.SeekerJobCardRepository;
import com.jobportal.jobPortalBE.repository.SeekerProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

import java.util.Objects;


@Service
@RequiredArgsConstructor
public class SeekerJobCardService {

    private final SeekerJobCardRepository seekerJobCardRepository;
    private final SeekerJobCardIndexRepository esRepo;
    private final ElasticsearchClient esClient;
    private final SeekerProfileRepository seekerProfileRepository;

    // Save Job (MySQL + Elasticsearch)
    public SeekerJobCardModal saveJob(SeekerJobCardModal job) {
        SeekerJobCardModal saved = seekerJobCardRepository.save(job);
        mapToIndex(saved);
        return saved;
    }

//    add data from mysql to elastic index
//    @PostConstruct
//    public void syncMysqlToES() {
//    List<SeekerJobCardModal> allJobs = seekerJobCardRepository.findAll();
//    List<SeekerJobCardIndex> indexList = new ArrayList<>();
//
//    for (SeekerJobCardModal job : allJobs) {
//        indexList.add(mapToIndex(job));
//    }
//
//    esRepo.saveAll(indexList);
//    System.out.println("Synced " + indexList.size() + " jobs to Elasticsearch.");
//    }
//    // Reindex all jobs on startup
//    @PostConstruct
//    public void reindexAllJobs() {
//        List<SeekerJobCardModal> allJobs = seekerJobCardRepository.findAll();
//        esRepo.deleteAll();
//        allJobs.forEach(this::mapToIndex);
//        System.out.println("Reindexed " + allJobs.size() + " jobs to Elasticsearch.");
//    }


    //Matched jobs according to seekerProfile skills and job card requirement
    public List<SeekerJobCardModal> getMatchedJobCards(Long seekerId) {

        SeekerProfileModal seeker = seekerProfileRepository.findById(seekerId)
                .orElseThrow(() -> new RuntimeException("Seeker not found"));

        List<String> seekerSkills = Arrays.stream(seeker.getSkills().split(","))
                .map(String::trim)
                .map(String::toLowerCase)
                .toList();

        List<SeekerJobCardModal> allJobs = seekerJobCardRepository.findAll();

        return allJobs.stream()
                .filter(job -> {
                    List<String> jobSkills = Arrays.stream(job.getRequirements().split(","))
                            .map(String::trim)
                            .map(String::toLowerCase)
                            .toList();

                    return jobSkills.stream().anyMatch(seekerSkills::contains);
                })
                .toList();
    }


    // Update Job
    public SeekerJobCardModal updateJob(Long id, SeekerJobCardModal job) {
        SeekerJobCardModal existing = seekerJobCardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        existing.setTitle(job.getTitle());
        existing.setCompany(job.getCompany());
        existing.setLocation(job.getLocation());
        existing.setJobType(job.getJobType());
        existing.setSalary(job.getSalary());
        existing.setExperienceLevel(job.getExperienceLevel());
        existing.setDescription(job.getDescription());
        existing.setRequirements(job.getRequirements());
        existing.setBenefits(job.getBenefits());
        existing.setPostedDate(job.getPostedDate());
        existing.setApplicationDeadline(job.getApplicationDeadline());

        SeekerJobCardModal updated = seekerJobCardRepository.save(existing);
        mapToIndex(updated);
        return updated;
    }

    // Get all jobs from MySQL
    public List<SeekerJobCardModal> getJobCardDetails() {

        return seekerJobCardRepository.findAll();
    }

    // Search using single query bar (Elasticsearch)
    public List<String> searchJobsES(String query) {
        if (query == null || query.isBlank()) return List.of();

        String[] terms = query.toLowerCase().split("\\s+");

        try {
            SearchRequest request = SearchRequest.of(s -> s
                    .index("jobseeker_job")
                    .query(q -> q
                            .bool(b -> {
                                // Each term must appear in at least one field
                                for (String term : terms) {
                                    b.must(m -> m
                                            .multiMatch(mm -> mm
                                                    .query(term)
                                                    .fields("title", "company", "location", "jobType", "experienceLevel")
                                                    .fuzziness("AUTO")
                                            )
                                    );
                                }
                                return b;
                            })
                    )
            );

            return esClient.search(request, SeekerJobCardIndex.class)
                    .hits()
                    .hits()
                    .stream()
                    .map(hit -> hit.source().getId())
                    .toList();

        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        }
    }


    // Search + filter jobs
    public List<SeekerJobCardModal> searchFilterJob(
            String q,
            String title,
            String jobType,
            String location,
            String company,
            String experienceLevel
    ) {
        List<SeekerJobCardModal> jobs = seekerJobCardRepository.findAll();

        // Get IDs from Elasticsearch if q is provided
        List<String> matchedIds = (q == null || q.isBlank()) ? null : searchJobsES(q);

        return jobs.stream()
                .filter(job -> matchedIds == null || matchedIds.contains(String.valueOf(job.getId())))
                .filter(job -> title == null || title.isBlank() || job.getTitle().toLowerCase().contains(title.toLowerCase()))
                .filter(job -> jobType == null || jobType.isBlank() || job.getJobType().equalsIgnoreCase(jobType))
                .filter(job -> location == null || location.isBlank() || job.getLocation().equalsIgnoreCase(location))
                .filter(job -> company == null || company.isBlank() || job.getCompany().toLowerCase().contains(company.toLowerCase()))
                .filter(job -> experienceLevel == null || experienceLevel.isBlank() || job.getExperienceLevel().equalsIgnoreCase(experienceLevel))
                .toList();
    }


    // Index job to Elasticsearch with epoch millis conversion
    private SeekerJobCardIndex mapToIndex(SeekerJobCardModal job) {
        SeekerJobCardIndex index = new SeekerJobCardIndex();
        index.setId(String.valueOf(job.getId()));
        index.setTitle(job.getTitle());
        index.setCompany(job.getCompany());
        index.setLocation(job.getLocation());
        index.setJobType(job.getJobType());
        index.setExperienceLevel(job.getExperienceLevel());
        index.setSalary(job.getSalary());
        index.setDescription(job.getDescription());
        index.setRequirements(job.getRequirements());
        index.setBenefits(job.getBenefits());
        index.setPostedDate(job.getPostedDate());
        index.setApplicationDeadline(job.getApplicationDeadline());
        return index;
    }


    // Reindex all jobs on startup
//    @PostConstruct
//    public void reindexAllJobs() {
//        List<SeekerJobCardModal> allJobs = seekerJobCardRepository.findAll();
//        esRepo.deleteAll();
//        allJobs.forEach(this::indexJobToES);
//        System.out.println("Reindexed " + allJobs.size() + " jobs to Elasticsearch.");
//    }

}
