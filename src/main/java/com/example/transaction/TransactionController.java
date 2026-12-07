package com.example.transaction;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TransactionController {
	@GetMapping("/hello")
	public String sayhello()
	{
		return "transaction service is working"; 
	}

}
