package com.expensetracker.expense_tracker.converter;

import com.expensetracker.expense_tracker.dto.request.CategoryRequestDTO;
import com.expensetracker.expense_tracker.entity.Category;
import com.expensetracker.expense_tracker.entity.User;
import jakarta.transaction.Transactional;

public class CategoryConverter {


    @Transactional
    public static Category saveCategory(CategoryRequestDTO requestDTO, User user){

        Category category = new Category();

        category.setName(requestDTO.getName());
        category.setType(requestDTO.getType());
        category.setUser(user);

        return category;
    }

    @Transactional
    public static Category updateCategory(CategoryRequestDTO requestDTO, Category category){

        category.setName(requestDTO.getName());
        category.setType(requestDTO.getType());

        return category;
    }
}
