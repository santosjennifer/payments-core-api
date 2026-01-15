package com.santos.controller;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.santos.exception.BusinessException;
import com.santos.model.dto.PayableSummaryResponse;
import com.santos.service.PayableService;

import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/payables")
@Tag(name = "Payable")
public class PayableController {

	private PayableService service;

	public PayableController(PayableService service) {
		this.service = service;
	}

	@GetMapping("/summary")
	public ResponseEntity<PayableSummaryResponse> getPayableSummary(
			@RequestParam Long merchantId,
			@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
			@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) throws BusinessException {

		return ResponseEntity.ok(service.calculatePayableSummary(merchantId, startDate, endDate));
	}

}
