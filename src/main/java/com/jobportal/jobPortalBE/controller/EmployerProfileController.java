package com.jobportal.jobPortalBE.controller;

import com.jobportal.jobPortalBE.modal.Employer.EmployerProfileModal;
import com.jobportal.jobPortalBE.service.EmployerProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/employer/profile")
public class EmployerProfileController {
    @Autowired
    private EmployerProfileService service;

    // Save a Profile
    //http://localhost:8080/employer/profile/create/{id}
    @PostMapping("/create/{employerId}")
    public EmployerProfileModal createProfile(
            @PathVariable Long employerId,
            @RequestBody EmployerProfileModal profile) {
        return service.createProfile(employerId, profile);
    }

    //-----update the data-----
//http://localhost:8080/employer/profile/update/{id}
    @PutMapping("/update/{employerId}")
    public EmployerProfileModal update(@PathVariable Long id, @RequestBody EmployerProfileModal profile) {
        return service.updateProfile(id, profile);
    }

    //for uploading logo  this api will go in front end image upload button
    //http://localhost:8080/employer/profile/{id}/uploadLogo
    @PostMapping(value = "/{id}/uploadLogo", consumes = "multipart/form-data")
    public ResponseEntity<?> uploadLogo(
            @PathVariable("id") Long id,
            @RequestParam("logo") MultipartFile logo) {

        try {

            EmployerProfileModal updatedData = service.uploadLogo(id, logo);
            System.out.println("i amm here");
            return ResponseEntity.ok(updatedData);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body(
                    Map.of("error", "OOPS! Something Went Wrong!", "message", e.getMessage())

            );
        }
    }
}






//----delete the data
//http://localhost:8080/employer/profile/delete/{id}
//    @DeleteMapping("/delete/{employerId}")
//    public String delete(@PathVariable Long id) {
//
//        return service.deleteProfile(id);
//    }
//}
//    //---get data by id
//    //http://localhost:8080/employer/profile/1
//    @GetMapping("/{id}")
//    public EmployerProfileModal getById(@PathVariable Long id) {
//
//        return service.getProfileById(id);
//    }
//
//    //-----get all the data---
////http://localhost:8080/employerProfile
//    @GetMapping
//    public List<EmployerProfileModal> getAll() {
//
//        return service.getAllProfiles();
//    }


//this is the json Format
//   //http://localhost:8080/employer/profile/create/{id}
//{
//  "companyName": "TCS",
//  "companyDescription": "Tata Consultancy Services is a global IT services and consulting company.",
//  "companyWebsite": "https://www.tcs.com",
//  "companySize": 50000,
//  "industry": "Information Technology",
//  "address": "Baner Road",
//  "city": "pune",
//  "state": "Maharashtra",
//  "zipCode": 411045,
//  "phone": "9876543210",
//  "email": "hr@tcs.com",
//  "contactPerson": "Rahul Sharma",
//  "designation": "HR Manager"
//}

//
