package com.medication.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.medication.backend.model.Profile;
import com.medication.backend.payload.request.ProfileDTO;
import com.medication.backend.security.services.UserDetailsImpl;
import com.medication.backend.service.ProfileService;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/profile")
public class ProfileController {

    @Autowired
    ProfileService profileService;

    @GetMapping("/me")
    @PreAuthorize("hasRole('PATIENT') or hasRole('DOCTOR') or hasRole('PHARMACIST') or hasRole('ADMIN')")
    public ResponseEntity<?> getMyProfile() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();

        try {
            Profile profile = profileService.getProfile(userDetails.getId());
            return ResponseEntity.ok(profile);
        } catch (Exception e) {
            // If profile doesn't exist, we might want to return 404 or an empty profile or
            // even create one.
            // For now, let's return a message or handle it.
            return ResponseEntity.badRequest().body("Profile not found or error fetching profile: " + e.getMessage());
        }
    }

    @PutMapping("/me")
    @PreAuthorize("hasRole('PATIENT') or hasRole('DOCTOR') or hasRole('PHARMACIST') or hasRole('ADMIN')")
    public ResponseEntity<?> updateMyProfile(@RequestBody ProfileDTO profileDTO) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();

        try {
            Profile updatedProfile = profileService.updateProfile(userDetails.getId(), profileDTO);
            return ResponseEntity.ok(updatedProfile);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error updating profile: " + e.getMessage());
        }
    }
}
