package com.jobportal.jobPortalBE.service;

import com.jobportal.jobPortalBE.Exception.ResourceNotFoundException;
import com.jobportal.jobPortalBE.modal.JobSeeker.SeekerProfileModal;
import com.jobportal.jobPortalBE.modal.JobSeeker.SeekerRegistrationModal;
import com.jobportal.jobPortalBE.repository.SeekerProfileRepository;
import com.jobportal.jobPortalBE.repository.SeekerRegistrationRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class SeekerProfileService {

    private final SeekerProfileRepository profileRepo;
    private final SeekerRegistrationRepository regRepo;

    public SeekerProfileService(SeekerProfileRepository profileRepo,
                                SeekerRegistrationRepository regRepo) {
        this.profileRepo = profileRepo;
        this.regRepo = regRepo;
    }


    public SeekerProfileModal getByRegistrationId(Long seeker_reg_id) {
        return profileRepo.findById(seeker_reg_id)
                .orElseThrow(() -> new ResourceNotFoundException("Profile not found for registrationId: " + seeker_reg_id));

    }

    // CREATE - fails if profile already exists
    public SeekerProfileModal create(Long seeker_reg_id, SeekerProfileModal incoming) {
        if (incoming == null) throw new IllegalArgumentException("Request body is null");

        // ensure registration exists
        SeekerRegistrationModal registration = regRepo.findById(seeker_reg_id)
                .orElseThrow(() -> new ResourceNotFoundException("Registration not found: " + seeker_reg_id));

        // prevent duplicate profile

        if (profileRepo.findById(seeker_reg_id).isPresent()) {
            throw new IllegalStateException("Profile already exists for registrationId: " + seeker_reg_id);
        }

        // link both sides
        incoming.setSeekerRegistration(registration);
        registration.setProfile(incoming);

        try {
            // save profile (profile owns FK). Cascade won't re-save registration because reg is managed.
            return profileRepo.save(incoming);
        } catch (DataIntegrityViolationException ex) {
            // typical cause: DB constraint violation (unique FK or nulls)
            throw new RuntimeException("Unable to create profile: " + ex.getMostSpecificCause().getMessage(), ex);
        }
    }

    // UPDATE - requires existing profile
    public SeekerProfileModal update(Long regId, SeekerProfileModal incoming) {
        if (incoming == null) throw new IllegalArgumentException("Request body is null");

        SeekerProfileModal profile = profileRepo.findById(regId)
                .orElseThrow(() -> new ResourceNotFoundException("Profile not found for registrationId: " + regId));

        // copy allowed fields (do not overwrite id and seekerRegistration)
        profile.setFirstName(incoming.getFirstName());
        profile.setLastName(incoming.getLastName());
        profile.setEmail(incoming.getEmail());
        profile.setPhone(incoming.getPhone());//it was phone earlier
        profile.setDateOfBirth(incoming.getDateOfBirth());
        profile.setGender(incoming.getGender());
        profile.setMaritalStatus(incoming.getMaritalStatus());
        //profile.setCategory(incoming.getCategory());
        profile.setDifferentlyAbled(incoming.getDifferentlyAbled());
        profile.setCareerBreak(incoming.getCareerBreak());
        profile.setPermanentAddress(incoming.getPermanentAddress());
        profile.setCurrentAddress(incoming.getCurrentAddress());
        profile.setPincode(incoming.getPincode());
        profile.setCity(incoming.getCity());
        profile.setState(incoming.getState());

        profile.setCurrentEmployment(incoming.getCurrentEmployment());
        profile.setDesignation(incoming.getDesignation());
        profile.setOrganization(incoming.getOrganization());
        profile.setCurrentCTC(incoming.getCurrentCTC());
        profile.setNoticePeriod(incoming.getNoticePeriod());

        return profileRepo.save(profile);
    }


    public void delete(Long seeker_reg_id) {
        SeekerProfileModal profile = profileRepo.findById(seeker_reg_id)
                .orElseThrow(() -> new ResourceNotFoundException("Profile not found for registrationId: " + seeker_reg_id));


        // break bidirectional link (optional)
        SeekerRegistrationModal reg = profile.getSeekerRegistration();
        if (reg != null) {
            reg.setProfile(null);
        }

        profileRepo.delete(profile);
    }
}
