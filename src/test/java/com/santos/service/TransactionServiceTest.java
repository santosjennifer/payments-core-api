package com.santos.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.santos.infrastructure.repository.PayableRepository;
import com.santos.infrastructure.repository.TransactionRepository;
import com.santos.model.dto.TransactionRequest;
import com.santos.model.dto.TransactionResponse;
import com.santos.model.entity.Payable;
import com.santos.model.entity.Transaction;
import com.santos.model.enums.PayableStatus;
import com.santos.model.enums.PaymentMethod;

@ExtendWith(MockitoExtension.class)
public class TransactionServiceTest {

	@Mock
	private TransactionRepository transactionRepository;

	@Mock
	private PayableRepository payableRepository;

	@InjectMocks
	private TransactionService transactionService;

	@Test
	void shouldCreateTransactionAndPayableForCreditCard() {
		TransactionRequest request = new TransactionRequest(
				new BigDecimal("100.00"), 
				"T-Shirt Black M",
				PaymentMethod.CREDIT_CARD, 
				"4338123412341234", 
				"John Smith", 
				YearMonth.of(2028, 12), 
				"123", 
				1L
		);

		TransactionResponse response = transactionService.createTransaction(request);

		ArgumentCaptor<Transaction> txCaptor = ArgumentCaptor.forClass(Transaction.class);

		ArgumentCaptor<Payable> payableCaptor = ArgumentCaptor.forClass(Payable.class);

		verify(transactionRepository).save(txCaptor.capture());
		verify(payableRepository).save(payableCaptor.capture());

		Transaction savedTx = txCaptor.getValue();
		Payable savedPayable = payableCaptor.getValue();

		assertEquals("1234", savedTx.getCardLastFour());
		assertEquals(new BigDecimal("100.00"), savedTx.getAmount());

		assertEquals(PayableStatus.WAITING_FUNDS, savedPayable.getStatus());
		assertEquals(LocalDate.now().plusDays(30), savedPayable.getPaymentDate());
		assertEquals(0, savedPayable.getDiscount().compareTo(new BigDecimal("4.00")));
		assertEquals(0, savedPayable.getTotal().compareTo(new BigDecimal("96.00")));

		assertEquals(savedTx.getId(), response.getTransactionId());
	}
	
	@Test
	void shouldCreateTransactionAndPayableForDebitCard() {
		TransactionRequest request = new TransactionRequest(
				new BigDecimal("120.00"), 
				"T-Shirt Red P",
				PaymentMethod.DEBIT_CARD, 
				"4111111111111111", 
				"John Smith", 
				YearMonth.of(2029, 03), 
				"321", 
				10L
		);

		TransactionResponse response = transactionService.createTransaction(request);

		ArgumentCaptor<Transaction> txCaptor = ArgumentCaptor.forClass(Transaction.class);

		ArgumentCaptor<Payable> payableCaptor = ArgumentCaptor.forClass(Payable.class);

		verify(transactionRepository).save(txCaptor.capture());
		verify(payableRepository).save(payableCaptor.capture());

		Transaction savedTx = txCaptor.getValue();
		Payable savedPayable = payableCaptor.getValue();

		assertEquals("1111", savedTx.getCardLastFour());
		assertEquals(new BigDecimal("120.00"), savedTx.getAmount());

		assertEquals(PayableStatus.PAID, savedPayable.getStatus());
		assertEquals(LocalDate.now(), savedPayable.getPaymentDate());
		assertEquals(0, savedPayable.getDiscount().compareTo(new BigDecimal("2.40")));
		assertEquals(0, savedPayable.getTotal().compareTo(new BigDecimal("117.60")));

		assertEquals(savedTx.getId(), response.getTransactionId());
	}
}
