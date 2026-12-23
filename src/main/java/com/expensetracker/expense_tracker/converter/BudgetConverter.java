package com.expensetracker.expense_tracker.converter;

import com.expensetracker.expense_tracker.dto.request.BudgetRequestDTO;
import com.expensetracker.expense_tracker.entity.Budget;
import com.expensetracker.expense_tracker.entity.Category;
import com.expensetracker.expense_tracker.entity.User;

public class BudgetConverter {

    public static Budget saveBudget(
            BudgetRequestDTO request,
            User user,
            Category category
    ){
        Budget budget = new Budget();
        budget.setAmount(request.getAmount());
        budget.setMonth(request.getMonth());
        budget.setYear(request.getYear());
        budget.setUser(user);
        budget.setCategory(category);

        return budget;
    }

    public static Budget updateBudget(
            Budget budget,
            BudgetRequestDTO requestDTO,
            Category category
    ){
        budget.setAmount(requestDTO.getAmount());
        budget.setMonth(requestDTO.getMonth());
        budget.setYear(requestDTO.getYear());
        budget.setCategory(category);

        return budget;
    }
}
