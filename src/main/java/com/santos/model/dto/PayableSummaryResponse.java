package com.santos.model.dto;

import java.math.BigDecimal;

public class PayableSummaryResponse {

	private BigDecimal totalPaid;
	private BigDecimal totalFees;
	private BigDecimal totalWaitingFunds;

	public PayableSummaryResponse(BigDecimal totalPaid, BigDecimal totalFees, BigDecimal totalWaitingFunds) {
		this.totalPaid = totalPaid;
		this.totalFees = totalFees;
		this.totalWaitingFunds = totalWaitingFunds;
	}

	public static PayableSummaryResponse from(BigDecimal paid, BigDecimal fees, BigDecimal waiting) {
		return new PayableSummaryResponse(paid, fees, waiting);
	}

	public BigDecimal getTotalPaid() {
		return totalPaid;
	}

	public BigDecimal getTotalFees() {
		return totalFees;
	}

	public BigDecimal getTotalWaitingFunds() {
		return totalWaitingFunds;
	}

}
