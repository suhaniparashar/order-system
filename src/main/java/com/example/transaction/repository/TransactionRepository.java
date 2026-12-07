
package com.example.transaction.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.transaction.entity.Transection;


public interface TransactionRepository extends JpaRepository<Transection, Long> {

}
