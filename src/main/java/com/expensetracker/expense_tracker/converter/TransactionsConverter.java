package com.expensetracker.expense_tracker.converter;

import com.expensetracker.expense_tracker.dto.request.TransactionRequestDTO;
import com.expensetracker.expense_tracker.entity.Category;
import com.expensetracker.expense_tracker.entity.FinancialTransaction;
import com.expensetracker.expense_tracker.entity.User;

public class TransactionsConverter {

    public static FinancialTransaction saveTransaction(
            TransactionRequestDTO request,
            User user,
            Category category
    ){
        FinancialTransaction transaction = new FinancialTransaction();

        transaction.setAmount(request.getAmount());
        transaction.setDescription(request.getDescription());
        transaction.setTransactionDate(request.getTransactionDate());
        transaction.setType(request.getType());

        transaction.setUser(user);
        transaction.setCategory(category);

        return transaction;
    }

    public static FinancialTransaction updateTransaction(
            TransactionRequestDTO request,
            FinancialTransaction transaction,
            Category category
    ){
        transaction.setAmount(request.getAmount());
        transaction.setType(request.getType());
        transaction.setDescription(request.getDescription());
        transaction.setTransactionDate(request.getTransactionDate());
        transaction.setCategory(category);

        return transaction;
    }

}
