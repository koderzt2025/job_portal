package com.jobportal.jobPortalBE.controller;

import com.jobportal.jobPortalBE.dto.ApiResponse;
import com.jobportal.jobPortalBE.modal.Employer.EmployerProfileModal;
import com.jobportal.jobPortalBE.service.SeekerCompanyCardService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/seeker/find-company")
@RequiredArgsConstructor
@CrossOrigin("*")

public class SeekerCompanyCardController {

    private final SeekerCompanyCardService service;

    //Will go to employer
    // Save a company (MySQL + Elasticsearch)
//    @PostMapping
//    public ResponseEntity<EmployerProfileModal> saveCompany(@RequestBody EmployerProfileModal company) {
//        return ResponseEntity.ok(service.saveCompany(company));
//    }

    // Get all companies
    @GetMapping
    public ResponseEntity<ApiResponse<List<EmployerProfileModal>>> getAllCompanies() {
        List<EmployerProfileModal> result =
                service.getAll();

        ApiResponse<List<EmployerProfileModal>> response =
                new ApiResponse<>(
                        true,
                        1,
                        "ALL Company cards results fetched successfully",
                        result,
                        result.size()
                );

        return ResponseEntity.ok(response);

    }


    @GetMapping("/search-filter")
    public ResponseEntity<ApiResponse<List<EmployerProfileModal>>> searchFilterCompanies(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) String companyName,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String industry
    ) {

        List<EmployerProfileModal> result =
                service.searchFilterCompanies(q, companyName, city, industry);

        ApiResponse<List<EmployerProfileModal>> response =
                new ApiResponse<>(
                        true,
                        1,
                        "Company card Search&Filter results fetched successfully",
                        result,
                        result.size()
                );

        return ResponseEntity.ok(response);
    }

}


// Combined Search + Filter API
// GET /api/companies/search-filter?q=software&location=Mumbai&industry=IT
// -----------------------------------------------------
//    @GetMapping("/search-filter")
//    public ResponseEntity<List<SeekerCompanyCardModal>> searchFilterCompanies(
//            @RequestParam(required = false) String q,
//            @RequestParam(required = false) String name,
//            @RequestParam(required = false) String location,
//            @RequestParam(required = false) String industry
//    ) {
//        return ResponseEntity.ok(
//                service.searchFilterCompanies(q, name, location, industry)
//        );
//    }
