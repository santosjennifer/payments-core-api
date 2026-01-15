package com.santos.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.santos.model.dto.TransactionRequest;
import com.santos.model.dto.TransactionResponse;
import com.santos.service.TransactionService;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/transaction")
@Tag(name = "Transaction")
@OpenAPIDefinition(info = @Info(title = "Payments Core API", version = "v1.0", description = "Documentation of Payments Core API"))
public class TransactionController {

	private TransactionService service;

	public TransactionController(TransactionService service) {
		this.service = service;
	}

	@PostMapping
	public ResponseEntity<TransactionResponse> createTransaction(@Valid @RequestBody TransactionRequest transaction) {
		return ResponseEntity.ok(service.createTransaction(transaction));
	}

}
