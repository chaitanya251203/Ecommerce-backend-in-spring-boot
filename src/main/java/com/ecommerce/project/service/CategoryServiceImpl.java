package com.ecommerce.project.service;
import com.ecommerce.project.model.Category;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;

@Service
public class CategoryServiceImpl implements CategoryService{
    private List<Category> categories = new ArrayList<>();
    private Long nextID= 1L;

    @Override
    public List<Category> getAllCategories() {
        return categories;
    }

    @Override
    public void createCategory(Category category) {
        category.setCategoryID(nextID++);
        categories.add(category);

    }

    @Override
    public String deleteCategoryID(Long categoryID) {
        Category category = categories.stream().filter(c ->
                c.getCategoryID().equals(categoryID)).findFirst().orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Resource not found"));

        categories.remove(category);
        return "Category with category id: "+ categoryID + " removed successfully!";
    }

    @Override
    public Category updateCategory(Category category, Long categoryID) {
        Optional<Category> optionalCategory = categories.stream().filter(c ->
                c.getCategoryID().equals(categoryID)).findFirst();

        if(optionalCategory.isPresent()){
            Category existingCategory = optionalCategory.get();
            existingCategory.setCategoryName(category.getCategoryName());
            return existingCategory;
        }
        else{
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "category not found");
        }

    }


}
