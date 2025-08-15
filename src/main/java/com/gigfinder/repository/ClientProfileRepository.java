package com.gigfinder.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.gigfinder.model.ClientProfile;

@Repository
public interface ClientProfileRepository extends JpaRepository<ClientProfile, Long> {
}
