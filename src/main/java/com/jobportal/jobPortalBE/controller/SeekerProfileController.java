package com.jobportal.jobPortalBE.controller;

import com.jobportal.jobPortalBE.modal.JobSeeker.SeekerProfileModal;
import com.jobportal.jobPortalBE.service.SeekerProfileService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/seeker/profile")
@CrossOrigin("*")
public class SeekerProfileController {

    private final SeekerProfileService service;

    public SeekerProfileController(SeekerProfileService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping("/create/{registrationId}")
    public ResponseEntity<SeekerProfileModal> createProfile(
            @PathVariable Long registrationId,
            @RequestBody SeekerProfileModal incoming) {

        SeekerProfileModal created = service.create(registrationId, incoming);
        return ResponseEntity.ok(created);
    }

    // UPDATE
    @PutMapping("/update/{registrationId}")
    public ResponseEntity<SeekerProfileModal> updateProfile(
            @PathVariable Long registrationId,
            @RequestBody SeekerProfileModal incoming) {

        SeekerProfileModal updated = service.update(registrationId, incoming);
        return ResponseEntity.ok(updated);
    }

    // GET
    @GetMapping("/retrieve/{registrationId}")
    public ResponseEntity<SeekerProfileModal> getProfile(@PathVariable Long registrationId) {
        return ResponseEntity.ok(service.getByRegistrationId(registrationId));
    }

    // DELETE
    @DeleteMapping("/delete/{registrationId}")
    public ResponseEntity<Void> delete(@PathVariable Long registrationId) {
        service.delete(registrationId);
        return ResponseEntity.noContent().build();
    }
}
//one to one with registrayion
//localhost:8081/seeker/profile/create/4
//{
//        "firstName": "Amol",
//        "lastName": "Bonde",
//        "email": "amol@example.com",
//        "phone": "9876543210",
//        "dateOfBirth": "1995-07-15",
//        "gender": "Male",
//        "maritalStatus": "Single",
//        "differentlyAbled": false,
//        "careerBreak": false,
//        "permanentAddress": "123 Main Road",
//        "currentAddress": "XYZ Street",
//        "pincode": "411001",
//        "city": "Pune",
//        "state": "Maharashtra",
//
//        "currentEmployment": "Full-Time",
//        "designation": "Java Developer",
//        "organization": "TechCorp",
//        "currentCTC": "6 LPA",
//        "workExperience": "3 years",
//        "isCurrentlyEmployed": true,
//        "noticePeriod": "30 days",
//
//        "highestEducation": "B.E. Computer Science",
//        "educationDetails": "Graduated 2017",
//        "certifications": "Java, Spring Boot",
//        "skills": "Java, Spring Boot, SQL",
//
//        "preferredLocations": "Pune, Mumbai",
//        "expectedCTC": "8 LPA",
//        "jobType": "Full-Time",
//        "preferredShift": "Day",
//        "expectedJobType": "Developer"
//        }

