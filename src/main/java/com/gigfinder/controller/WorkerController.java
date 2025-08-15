package com.gigfinder.controller;

import com.gigfinder.model.User;
import com.gigfinder.model.WorkerProfile;
import com.gigfinder.repository.UserRepository;
import com.gigfinder.repository.WorkerProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/workers")
public class WorkerController {

    @Autowired
    private WorkerProfileRepository workerProfileRepository;

    @Autowired
    private UserRepository userRepository;

    // Register or update worker profile for authenticated user
    @PostMapping
    public ResponseEntity<?> registerOrUpdateWorker(@RequestBody WorkerProfile profile) {
        try {
            String userEmail = SecurityContextHolder.getContext().getAuthentication().getName();
            Optional<User> userOpt = userRepository.findByEmail(userEmail);
            if (userOpt.isEmpty()) {
                return ResponseEntity.badRequest().body("User not found");
            }
            User user = userOpt.get();
            profile.setUser(user);

            if (profile.getRadiusKm() == null) {
                profile.setRadiusKm(5);
            }
            if (profile.getVerificationStatus() == null) {
                profile.setVerificationStatus(com.gigfinder.model.enums.VerificationStatus.PENDING);
            }

            if (profile.getCreatedAt() == null) {
                profile.setCreatedAt(OffsetDateTime.now());
            } else {
                profile.setUpdatedAt(OffsetDateTime.now());
            }

            WorkerProfile savedProfile = workerProfileRepository.save(profile);
            return ResponseEntity.ok(savedProfile);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Failed to save worker profile: " + e.getMessage());
        }
    }

    // List all workers
    @GetMapping
    public List<WorkerProfile> getAllWorkers() {
        return workerProfileRepository.findAll();
    }

    // Search workers by skill
    @GetMapping("/search")
    public List<WorkerProfile> searchWorkersBySkill(@RequestParam String skill) {
        return workerProfileRepository.findBySkillsContaining(skill);
    }
}
