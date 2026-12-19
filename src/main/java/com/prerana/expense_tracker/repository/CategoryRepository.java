package com.prerana.expense_tracker.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.prerana.expense_tracker.entity.CategoryEntity;

public interface CategoryRepository extends JpaRepository<CategoryEntity, Long> {
	
	// select * from categories where profile_id = ?1
	List<CategoryEntity> findByProfileId(Long profileId);
	
	//select * from categories where id = ?1 and profile_id =?2
	Optional<CategoryEntity> findByIdAndProfileId(Long id, Long profileId);
	
	//select * from categories where type = ?1 and profile_Id = ?2
	List<CategoryEntity> findByTypeAndProfileId(String Type, Long profileId);

	
	Boolean existsByNameAndProfileId(String name, Long profileId);
	
}
