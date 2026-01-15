package com.santos.model.dto;

import java.math.BigDecimal;
import java.util.UUID;

import com.santos.model.entity.Transaction;
import com.santos.model.enums.PaymentMethod;

public class TransactionResponse {
	
    private UUID transactionId;
    private BigDecimal amount;
    private String description;
    private PaymentMethod paymentMethod;
    private String cardLastFourDigits;
    
	public TransactionResponse(UUID transactionId, BigDecimal amount, String description, PaymentMethod paymentMethod,
			String cardLastFourDigits) {
		this.transactionId = transactionId;
		this.amount = amount;
		this.description = description;
		this.paymentMethod = paymentMethod;
		this.cardLastFourDigits = cardLastFourDigits;
	}
	
	public static TransactionResponse from(Transaction transaction) {
        return new TransactionResponse(
            transaction.getId(),
            transaction.getAmount(),
            transaction.getDescription(),
            transaction.getPaymentMethod(),
            transaction.getCardLastFour()
        );
    }

	public UUID getTransactionId() {
		return transactionId;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public String getDescription() {
		return description;
	}

	public PaymentMethod getPaymentMethod() {
		return paymentMethod;
	}

	public String getCardLastFourDigits() {
		return cardLastFourDigits;
	}

}
