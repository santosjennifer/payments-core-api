package com.santos.infrastructure.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.santos.model.entity.Payable;

@Repository
public interface PayableRepository extends JpaRepository<Payable, UUID>{

	 List<Payable> findByMerchantIdAndPaymentDateBetween(Long merchantId, LocalDate startDate, LocalDate endDate);
	
}
