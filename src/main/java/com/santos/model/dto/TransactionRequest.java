package com.santos.model.dto;

import java.math.BigDecimal;
import java.time.YearMonth;

import org.hibernate.validator.constraints.CreditCardNumber;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.santos.model.enums.PaymentMethod;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class TransactionRequest {
	
	@NotNull(message = "The amount must be stated.")
	@Positive(message = "The amount must be greater than 0.")
	@DecimalMin(value = "0.01", message = "The amount must be at least 0.01")
	private BigDecimal amount;
	
	@NotNull(message = "The description must be provided.")
    private String description;
	
	@NotNull(message = "The payment method must be specified.")
    private PaymentMethod paymentMethod;
	
	@CreditCardNumber(message = "The card number must be valid.")
	@NotNull(message = "The card number must be provided.")
	@Size(min = 13, max = 19, message = "The card number must be 13-19 digits")
    private String cardNumber;
    
	@NotNull(message = "The card holder must be provided.")
    private String cardHolder;
    
	@NotNull(message = "The card expiration must be provided.")
	@FutureOrPresent(message = "The card expiration must be in the future or present month.")
	@JsonFormat(pattern = "yyyy-MM")
    private YearMonth cardExpiration;
    
    @NotBlank(message = "The CVV must be provided.")
    @Pattern(regexp = "^[0-9]{3,4}$", message = "The CVV must be 3 or 4 digits.")
    private String cardCvv;
    
    @NotNull(message = "The merchant id must be provided.")
    @Positive(message = "The merchant id must be positive.")
    private Long merchantId;
    
	public TransactionRequest(BigDecimal amount, String description, PaymentMethod paymentMethod, String cardNumber,
			String cardHolder, YearMonth cardExpiration, String cardCvv, Long merchantId) {
		this.amount = amount;
		this.description = description;
		this.paymentMethod = paymentMethod;
		this.cardNumber = cardNumber;
		this.cardHolder = cardHolder;
		this.cardExpiration = cardExpiration;
		this.cardCvv = cardCvv;
		this.merchantId = merchantId;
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

	public String getCardNumber() {
		return cardNumber;
	}

	public String getCardHolder() {
		return cardHolder;
	}

	public YearMonth getCardExpiration() {
		return cardExpiration;
	}

	public String getCardCvv() {
		return cardCvv;
	}

	public Long getMerchantId() {
		return merchantId;
	}
    
}
