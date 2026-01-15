package com.santos.model.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import com.santos.model.enums.PayableStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity(name = "payables")
public class Payable {
	
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
	
    private Long merchantId;
    
    @Enumerated(EnumType.STRING)
    private PayableStatus status;
    
    private LocalDate paymentDate;
    private BigDecimal subtotal;
    private BigDecimal discount;
    private BigDecimal total;
    

	public Payable(Long merchantId, PayableStatus status, LocalDate paymentDate, BigDecimal subtotal,
			BigDecimal discount, BigDecimal total) {
		this.merchantId = merchantId;
		this.status = status;
		this.paymentDate = paymentDate;
		this.subtotal = subtotal;
		this.discount = discount;
		this.total = total;
	}

	public static Payable create(Transaction transaction, PayableStatus status, LocalDate paymentDate, BigDecimal feePercentage) {
        BigDecimal discount = transaction.getAmount().multiply(feePercentage);
        BigDecimal total = transaction.getAmount().subtract(discount);

        return new Payable(
            transaction.getMerchantId(),
            status,
            paymentDate,
            transaction.getAmount(),
            discount,
            total
        );
    }

	public PayableStatus getStatus() {
		return status;
	}

	public LocalDate getPaymentDate() {
		return paymentDate;
	}

	public BigDecimal getDiscount() {
		return discount;
	}

	public BigDecimal getTotal() {
		return total;
	}
	
	public Long getMerchantId() {
		return merchantId;
	}

	public BigDecimal getSubtotal() {
		return subtotal;
	}

	public Payable() {}

	public void setStatus(PayableStatus status) {
		this.status = status;
	}

	public void setTotal(BigDecimal total) {
		this.total = total;
	}

	public void setDiscount(BigDecimal discount) {
		this.discount = discount;
	}

}
