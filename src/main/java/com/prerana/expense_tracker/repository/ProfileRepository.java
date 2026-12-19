package com.prerana.expense_tracker.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.prerana.expense_tracker.entity.ProfileEntity;



public interface ProfileRepository extends JpaRepository<ProfileEntity, Long> {

	//select * from profiles where email = ?
	Optional<ProfileEntity> findByEmail(String email);

	//select * from profiles where activation_token = ?
	Optional<ProfileEntity> findByActivationToken(String activationToken);
	
}
