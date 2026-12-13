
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
    public Transection updateTransection(long id,Transection newTransection)
    {
    	Transection existingTransection = transactionRepository.findById(id)
    			  .orElseThrow(() ->new RuntimeException( "transection is not found"));
    		existingTransection.setAmount(newTransection.getAmount());
    		existingTransection.setType(newTransection.getType());
    		existingTransection.setDescription(newTransection.getDescription());
    		existingTransection.setDate(newTransection.getDate());
    		
    		return transactionRepository.save(existingTransection);
    }
    
    
}
