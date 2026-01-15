package com.santos.factory;

import java.math.BigDecimal;

import com.santos.model.entity.Payable;
import com.santos.model.entity.Transaction;
import com.santos.model.enums.PayableStatus;
import com.santos.model.enums.PaymentMethod;

public class PayableFactory {

	private static final BigDecimal DEBIT_FEE = new BigDecimal("0.02");
	private static final BigDecimal CREDIT_FEE = new BigDecimal("0.04");

	public static Payable from(Transaction transaction) {
		if (transaction.getPaymentMethod() == PaymentMethod.DEBIT_CARD) {
			return Payable.create(transaction, PayableStatus.PAID, transaction.getCreatedAt().toLocalDate(), DEBIT_FEE);
		}

		return Payable.create(transaction, PayableStatus.WAITING_FUNDS,
				transaction.getCreatedAt().toLocalDate().plusDays(30), CREDIT_FEE);
	}

}
