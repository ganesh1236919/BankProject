package com.example.banking_app.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.banking_app.entity.TransactionHistory;
@Repository
public interface TransactionHistoryRepository  extends JpaRepository<TransactionHistory, Long>{
    List<TransactionHistory> findByAccountId(Long accountId);

}
