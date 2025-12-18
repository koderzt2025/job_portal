package com.jobportal.jobPortalBE.service;

import com.jobportal.jobPortalBE.modal.Employer.EmployerProfileModal;
import com.jobportal.jobPortalBE.modal.Employer.EmployerRegistrationModal;
import com.jobportal.jobPortalBE.repository.EmployerProfileRepository;
import com.jobportal.jobPortalBE.repository.EmployerRegistrationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Service
@RequiredArgsConstructor
public class EmployerProfileService {

    private final EmployerProfileRepository employerProfileRepository;
    private final EmployerRegistrationRepository employerRegistrationRepository;

    private SeekerCompanyCardService seekerCompanyCardService;

    // Setter injection to avoid circular dependency
    @Autowired
    public void setSeekerCompanyCardService(SeekerCompanyCardService service) {
        this.seekerCompanyCardService = service;
    }

    // CREATE
    public EmployerProfileModal createProfile(Long employerId, EmployerProfileModal profile) {

        EmployerRegistrationModal employer = employerRegistrationRepository
                .findById(employerId)
                .orElseThrow(() -> new RuntimeException("Employer not found with ID: " + employerId));

        profile.setEmployerRegistration(employer);

        EmployerProfileModal saved = employerProfileRepository.save(profile);

        // NEW → sync to ES
        if (seekerCompanyCardService != null) {
            seekerCompanyCardService.indexCompanyDirect(saved);
        }

        return saved;
    }


    // UPDATE
    public EmployerProfileModal updateProfile(Long id, EmployerProfileModal updatedProfile) {

        EmployerProfileModal existing = employerProfileRepository.findById(id).orElse(null);

        if (existing == null) return null;

        // copy fields
        existing.setCompanyName(updatedProfile.getCompanyName());
        existing.setLogo(updatedProfile.getLogo());
        existing.setCompanyDescription(updatedProfile.getCompanyDescription());
        existing.setCompanyWebsite(updatedProfile.getCompanyWebsite());
        existing.setCompanySize(updatedProfile.getCompanySize());
        existing.setIndustry(updatedProfile.getIndustry());
        existing.setAddress(updatedProfile.getAddress());
        existing.setCity(updatedProfile.getCity());
        existing.setState(updatedProfile.getState());
        existing.setZipCode(updatedProfile.getZipCode());
        existing.setPhone(updatedProfile.getPhone());
        existing.setEmail(updatedProfile.getEmail());
        existing.setContactPerson(updatedProfile.getContactPerson());
        existing.setDesignation(updatedProfile.getDesignation());
        existing.setFoundedYear(updatedProfile.getFoundedYear());
        existing.setOpenJobs(updatedProfile.getOpenJobs());
        existing.setBenefits(updatedProfile.getBenefits());

        EmployerProfileModal saved = employerProfileRepository.save(existing);

        // NEW → reindex in ES
        if (seekerCompanyCardService != null) {
            seekerCompanyCardService.indexCompanyDirect(saved);
        }

        return saved;
    }

    // UPLOAD LOGO
    public EmployerProfileModal uploadLogo(Long id, MultipartFile file) throws IOException {

        EmployerProfileModal profile = employerProfileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Company not found with ID: " + id));

        // Directory where logos will be stored (consider externalizing to application properties)
        String uploadDir = "uploads/logos/";
        File directory = new File(uploadDir);
        if (!directory.exists()) directory.mkdirs();

        // DELETE old files starting with this id_
        File[] oldFiles = directory.listFiles((dir, name) -> name.startsWith(id + "_"));
        if (oldFiles != null) {
            for (File f : oldFiles) {
                try {
                    boolean deleted = f.delete();
                    // optional: log deletion result
                } catch (Exception ex) {
                    // optional: log deletion failure but continue
                }
            }
        }

        // Prepare new file name and path
        String originalName = file.getOriginalFilename() != null ? file.getOriginalFilename() : (id + "_logo");
        String ext = "";
        int dot = originalName.lastIndexOf('.');
        if (dot >= 0) {
            ext = originalName.substring(dot);
        }
        String newFileName = id + "_" + System.currentTimeMillis() + ext; // timestamp to avoid collisions
        Path newFilePath = Paths.get(uploadDir, newFileName);

        // Save uploaded file to disk
        Files.copy(file.getInputStream(), newFilePath, StandardCopyOption.REPLACE_EXISTING);

        // Update DB with relative path (or full URL if you serve files)
        profile.setLogo(uploadDir + newFileName);
        EmployerProfileModal saved = employerProfileRepository.save(profile);

        // Re-index in ES after logo update
        if (seekerCompanyCardService != null) {
            seekerCompanyCardService.indexCompanyDirect(saved);
        }

        return saved;
    }
}
