package com.example.transaction;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.transaction.entity.Transection;
import com.example.transaction.service.TransactionService;

@RestController
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transectionServie) {
        this.transactionService = transectionServie;
    }

    @GetMapping("/hello")
    public String sayhello() {
        return "transaction service is working";
        
        @postmapping("/transactions")
        public Transection createtransection(@RequestBody Transection transaction) {
            return transactionService.createTransaction(transaction);
        }
    }
}