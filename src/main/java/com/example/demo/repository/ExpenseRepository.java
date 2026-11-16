package com.example.demo.repository;

import com.example.demo.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    // Iske andar kuch likhne ki zaroorat nahi hai, JpaRepository ke paas save, find, delete sab pehle se hota hai!
}