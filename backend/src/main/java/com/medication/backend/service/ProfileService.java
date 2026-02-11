package com.medication.backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.medication.backend.model.ERole;
import com.medication.backend.model.Profile;
import com.medication.backend.model.User;
import com.medication.backend.payload.request.ProfileDTO;
import com.medication.backend.repository.ProfileRepository;
import com.medication.backend.repository.UserRepository;

@Service
public class ProfileService {

    @Autowired
    private ProfileRepository profileRepository;

    @Autowired
    private UserRepository userRepository;

    public Profile getProfile(Long userId) {
        return profileRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Error: Profile not found for user id " + userId));
    }

    @Transactional
    public Profile updateProfile(Long userId, ProfileDTO profileDTO) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Error: User not found."));

        Profile profile = profileRepository.findByUser(user).orElse(new Profile(user));

        // Role-based validation and update
        boolean isPatient = user.getRoles().stream().anyMatch(r -> r.getName() == ERole.ROLE_PATIENT);
        boolean isDoctor = user.getRoles().stream().anyMatch(r -> r.getName() == ERole.ROLE_DOCTOR);
        boolean isPharmacist = user.getRoles().stream().anyMatch(r -> r.getName() == ERole.ROLE_PHARMACIST);

        if (isPatient) {
            profile.setMedicalHistory(profileDTO.getMedicalHistory());
            profile.setAddress(profileDTO.getAddress());
            profile.setPhone(profileDTO.getPhone());
        }

        if (isDoctor) {
            profile.setLicenseNumber(profileDTO.getLicenseNumber());
            profile.setSpecialization(profileDTO.getSpecialization());
        }

        if (isPharmacist) {
            profile.setShopName(profileDTO.getShopName());
            profile.setShopAddress(profileDTO.getShopAddress());
        }

        // Admins might be able to edit everything, or have their own fields.
        // For now, we only handle the specific requirements.

        return profileRepository.save(profile);
    }
}
