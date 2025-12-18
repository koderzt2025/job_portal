package com.jobportal.jobPortalBE.controller;
import com.jobportal.jobPortalBE.dto.ApiResponse;
import com.jobportal.jobPortalBE.modal.JobSeeker.SeekerJobCardModal;
import com.jobportal.jobPortalBE.service.SeekerJobCardService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/seeker/find-job")
@CrossOrigin("*")
@RequiredArgsConstructor
public class SeekerJobCardController {

    private final SeekerJobCardService seekerJobCardService;

    // will go to employer controller
    @PostMapping
    public SeekerJobCardModal saveJob(@RequestBody SeekerJobCardModal job) {

        return seekerJobCardService.saveJob(job);
    }
    // will go to employer controller
    @PutMapping("/{id}")
    public SeekerJobCardModal updateJob(@PathVariable Long id, @RequestBody SeekerJobCardModal job) {
        return seekerJobCardService.updateJob(id, job);
    }

//    http://localhost:8080/seeker/find-job/matched-jobs?seekerId=1
    @GetMapping("/matched-jobs")
    public List<SeekerJobCardModal> getMatchedJobs(@RequestParam Long seekerId) {
        return seekerJobCardService.getMatchedJobCards(seekerId);
    }

//    http://localhost:8080/seeker/find-job/search-filter?q=java
    @GetMapping("/search-filter")
    public ResponseEntity<ApiResponse<List<SeekerJobCardModal>>> searchFilter(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String jobType,
            @RequestParam(required = false) String location,
            @RequestParam(required = false) String company,
            @RequestParam(required = false) String experienceLevel
    ) {

        List<SeekerJobCardModal> result =
                seekerJobCardService.searchFilterJob(q, title, jobType, location, company, experienceLevel);

        ApiResponse<List<SeekerJobCardModal>> response =
                new ApiResponse<>(
                        true,
                        1,
                        "Job card Search&Filter results fetched successfully",
                        result,
                        result.size()
                );

        return ResponseEntity.ok(response);
    }

}
//    @GetMapping
//    public ResponseEntity<ApiResponse<List<SeekerJobCardModal>>> getAllJobs(){
//       List<SeekerJobCardModal> result =seekerJobCardService.getJobCardDetails();
//
//        ApiResponse<List<SeekerJobCardModal>> response =
//                new ApiResponse<>(
//                        true,
//                        1,
//                        "ALL Job cards results fetched successfully",
//                        result,
//                        result.size()
//                );
//
//        return ResponseEntity.ok(response);
//
//    }

//    // Single search bar
//    @GetMapping("/searchFilter")
//    public List<SeekerJobCardModal> searchFilter(
//            @RequestParam(required = false) String q,
//            @RequestParam(required = false) String title,
//            @RequestParam(required = false) String jobType,
//            @RequestParam(required = false) String location,
//            @RequestParam(required = false) String company,
//            @RequestParam(required = false) String experienceLevel
//    ) {
//        return seekerJobCardService.searchFilterJob(q, title, jobType, location, company, experienceLevel);
//    }
//    @GetMapping
//    public List<SeekerJobCardModal> getAllJobs() {
//        return seekerJobCardService.getJobCardDetails();
//    }
