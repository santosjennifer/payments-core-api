package com.santos.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.santos.exception.BusinessException;
import com.santos.infrastructure.repository.PayableRepository;
import com.santos.model.dto.PayableSummaryResponse;
import com.santos.model.entity.Payable;
import com.santos.model.enums.PayableStatus;

@Service
public class PayableService {

	private final PayableRepository repository;

	public PayableService(PayableRepository repository) {
		this.repository = repository;
	}

	public PayableSummaryResponse calculatePayableSummary(Long merchantId, LocalDate startDate, LocalDate endDate) throws BusinessException {
		
		validateParams(merchantId, startDate, endDate);

		List<Payable> payables = repository.findByMerchantIdAndPaymentDateBetween(merchantId, startDate, endDate);

		BigDecimal totalPaid = BigDecimal.ZERO;
		BigDecimal totalFees = BigDecimal.ZERO;
		BigDecimal totalWaitingFunds = BigDecimal.ZERO;

		for (Payable payable : payables) {
			if (payable.getStatus() == PayableStatus.PAID) {
				totalPaid = totalPaid.add(payable.getTotal());
				totalFees = totalFees.add(payable.getDiscount());
			} else if (payable.getStatus() == PayableStatus.WAITING_FUNDS) {
				totalWaitingFunds = totalWaitingFunds.add(payable.getTotal());
			}
		}

		return PayableSummaryResponse.from(totalPaid, totalFees, totalWaitingFunds);
	}

	private void validateParams(Long merchantId, LocalDate start, LocalDate end) throws BusinessException {
		if (merchantId == null || merchantId <= 0) {
			throw new BusinessException("Invalid merchantId");
		}
		if (start == null || end == null || start.isAfter(end)) {
			throw new BusinessException("Invalid date range");
		}
	}

}
