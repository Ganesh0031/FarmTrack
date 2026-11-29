package com.example.framtrack.repository;

import com.example.framtrack.entity.FarmerRegistration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FramerRegistrationRepository extends JpaRepository<FarmerRegistration,Long> {
    boolean existsByMobileNumber(String mobileNumber);

    Optional<FarmerRegistration> findByMobileNumber(String mobileNumber);
}
