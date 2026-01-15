package com.santos.model.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.UUID;

import com.santos.model.dto.TransactionRequest;
import com.santos.model.enums.PaymentMethod;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity(name = "transaction")
public class Transaction {
	
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private Long merchantId;
    private BigDecimal amount;
    private String description;

    @Enumerated(EnumType.STRING)
    private PaymentMethod paymentMethod;

    private String cardLastFour;
    private String cardHolder;
    private YearMonth cardExpiration;

    private LocalDateTime createdAt;
    
    public Transaction(Long merchantId, BigDecimal amount, String description, PaymentMethod paymentMethod,
			String cardLastFour, String cardHolder, YearMonth cardExpiration, LocalDateTime createdAt) {
		this.merchantId = merchantId;
		this.amount = amount;
		this.description = description;
		this.paymentMethod = paymentMethod;
		this.cardLastFour = cardLastFour;
		this.cardHolder = cardHolder;
		this.cardExpiration = cardExpiration;
		this.createdAt = createdAt;
	}


	public static Transaction from(TransactionRequest request) {
        return new Transaction(
            request.getMerchantId(),
            request.getAmount(),
            request.getDescription(),
            request.getPaymentMethod(),
            extractLastFour(request.getCardNumber()),
            request.getCardHolder(),
            request.getCardExpiration(),
            LocalDateTime.now()
        );
    }
    
    private static String extractLastFour(String cardNumber) {
        return cardNumber.substring(cardNumber.length() - 4);
	}

	public UUID getId() {
		return id;
	}

	public String getDescription() {
		return description;
	}

	public String getCardLastFour() {
		return cardLastFour;
	}

	public PaymentMethod getPaymentMethod() {
		return paymentMethod;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public Long getMerchantId() {
		return merchantId;
	}

	public String getCardHolder() {
		return cardHolder;
	}

	public YearMonth getCardExpiration() {
		return cardExpiration;
	}

}
