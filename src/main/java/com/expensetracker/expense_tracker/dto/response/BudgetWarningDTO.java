package com.expensetracker.expense_tracker.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BudgetWarningDTO {

    private String categoryName;

    private BigDecimal budgetAmount;

    private BigDecimal spentAmount;

    private BigDecimal transactionAmount;

    private BigDecimal projectedTotal;

    private BigDecimal exceededAmount;

    private String message;
}
