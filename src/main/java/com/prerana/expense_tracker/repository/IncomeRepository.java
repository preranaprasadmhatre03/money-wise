package com.prerana.expense_tracker.repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


import com.prerana.expense_tracker.entity.IncomeEntity;

public interface IncomeRepository extends JpaRepository<IncomeEntity, Long> {
	

	//select * from incomes where profile_id =?1 order by date desc
	List<IncomeEntity> findByProfileIdOrderByDateDesc(Long profileId);
	
	
	//select * from incomes where profile_id = ?1 order by date desc limit 5
	List<IncomeEntity> findTop5ByProfileIdOrderByDateDesc(Long profileId);
	
	
	@Query("SELECT SUM(i.amount) FROM IncomeEntity i WHERE i.profile.id = :profileId")
	BigDecimal findTotalExpenseByProfileId(@Param("profileId") Long profileId);
	
	
	//select * from incomes where profile_id = ?1 and date between ?2 and ?3 and name like %?4% 
	List<IncomeEntity> findByProfileIdAndDateBetweenAndNameContainingIgnoreCase(
			Long profileId,
			LocalDate startDate,
			LocalDate enddDate,
			String keyword,
			Sort sort
			);
	
	
	//select * from incomes where profile_id = ?1 and date between ?2 and ?3
	List<IncomeEntity> findByProfileIdAndDateBetween(Long profileId, LocalDate startDate, LocalDate endDate);

}
