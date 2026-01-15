package com.santos.service;

import org.springframework.stereotype.Service;

import com.santos.factory.PayableFactory;
import com.santos.infrastructure.repository.PayableRepository;
import com.santos.infrastructure.repository.TransactionRepository;
import com.santos.model.dto.TransactionRequest;
import com.santos.model.dto.TransactionResponse;
import com.santos.model.entity.Payable;
import com.santos.model.entity.Transaction;

import jakarta.transaction.Transactional;

@Service
public class TransactionService {
	
    private final TransactionRepository transactionRepository;
    private final PayableRepository payableRepository;
    
	public TransactionService(TransactionRepository transactionRepository, PayableRepository payableRepository) {
		this.transactionRepository = transactionRepository;
		this.payableRepository = payableRepository;
	}

    @Transactional
    public TransactionResponse createTransaction(TransactionRequest request) {

        Transaction transaction = Transaction.from(request);
        transactionRepository.save(transaction);

        Payable payable = PayableFactory.from(transaction);
        payableRepository.save(payable);

        return TransactionResponse.from(transaction);
    }

}
