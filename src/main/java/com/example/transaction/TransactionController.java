package com.example.transaction;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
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
    
    @PostMapping("/transection")
    public Transection createTransection(@RequestBody Transection transection)
    {
     return transactionService.createTransaction(transection);
    }
    @GetMapping("/transection")
     public List<Transection>getAllTransection(){
    	return transactionService.getAllTransactions();
    }
    @DeleteMapping("/transection/{id}")
    public String deletetransection(@PathVariable Long id)
    {
    	transactionService.deletetransection(id);
    	return "transection delte secessfully";
    }
    @PutMapping("/transection/{id}")
    public Transection updateTransection(@PathVariable Long id,
            @RequestBody Transection transection) {

        return transactionService.updateTransection(id, transection);
    }

    @GetMapping("/hello")
    public String sayhello() {
        return "transaction service is working";
        
        
        }
    }
