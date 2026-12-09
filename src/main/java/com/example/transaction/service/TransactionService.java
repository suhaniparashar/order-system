
package com.example.transaction.service;

import java.util.List;


import org.springframework.stereotype.Service;

import com.example.transaction.entity.Transection;
import com.example.transaction.repository.TransactionRepository;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;

    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public Transection createTransaction(Transection transaction) {
        return transactionRepository.save(transaction);
    }

    public List<Transection> getAllTransactions() {
        return transactionRepository.findAll();
    }
    
    public void deletetransection(long id){
    
    	 transactionRepository.deleteById(id);
    }
    
    
}
