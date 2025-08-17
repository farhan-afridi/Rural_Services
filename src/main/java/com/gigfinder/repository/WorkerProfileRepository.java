package com.gigfinder.repository;

import com.gigfinder.model.WorkerProfile;
import com.gigfinder.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface WorkerProfileRepository extends JpaRepository<WorkerProfile, Long> {
    List<WorkerProfile> findBySkillsContaining(String skill);
    
    Optional<WorkerProfile> findByUser(User user);
}
