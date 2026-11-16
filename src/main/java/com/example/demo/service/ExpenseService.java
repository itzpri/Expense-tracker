package com.example.demo.service;

import com.example.demo.model.Expense;
import com.example.demo.repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepository repository;

    // 1. Naya Expense Add karna
    public Expense addExpense(Expense expense) {
        return repository.save(expense);
    }

    // 2. Saare Expenses dekhna
    public List<Expense> getAllExpenses() {
        return repository.findAll();
    }

    // 3. ID se Expense dhoondhna
    public Optional<Expense> getExpenseById(Long id) {
        return repository.findById(id);
    }

    // 4. Expense Delete karna
    public void deleteExpense(Long id) {
        repository.deleteById(id);
    }

    public Expense updateExpense(Long id, Expense updatedExpense) {
    return repository.findById(id).map(expense -> {
        expense.setTitle(updatedExpense.getTitle());
        expense.setAmount(updatedExpense.getAmount());
        expense.setCategory(updatedExpense.getCategory());
        expense.setDate(updatedExpense.getDate());
        return repository.save(expense);
    }).orElse(null);
}
}

