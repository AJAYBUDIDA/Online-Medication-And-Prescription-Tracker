package com.medication.backend;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.medication.backend.model.ERole;
import com.medication.backend.model.Role;
import com.medication.backend.repository.RoleRepository;

@Component
public class RoleDataInitializer implements CommandLineRunner {

    @Autowired
    RoleRepository roleRepository;

    @Override
    public void run(String... args) throws Exception {
        // Initializing Roles
        if (roleRepository.findByName(ERole.ROLE_ADMIN).isEmpty()) {
            roleRepository.save(new Role(ERole.ROLE_ADMIN));
        }
        if (roleRepository.findByName(ERole.ROLE_PATIENT).isEmpty()) {
            roleRepository.save(new Role(ERole.ROLE_PATIENT));
        }
        if (roleRepository.findByName(ERole.ROLE_DOCTOR).isEmpty()) {
            roleRepository.save(new Role(ERole.ROLE_DOCTOR));
        }
        if (roleRepository.findByName(ERole.ROLE_PHARMACIST).isEmpty()) {
            roleRepository.save(new Role(ERole.ROLE_PHARMACIST));
        }
    }
}
