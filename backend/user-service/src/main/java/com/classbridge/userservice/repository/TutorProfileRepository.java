package com.classbridge.userservice.repository;

import com.classbridge.userservice.entity.TutorProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TutorProfileRepository extends JpaRepository<TutorProfile, UUID> {

}
