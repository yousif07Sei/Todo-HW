package com.ga.todo.controller;

import com.ga.todo.model.Category;
import com.ga.todo.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "/api")
public class CategoryController {
    private CategoryService categoryService;

    @Autowired
    public void setCategoryService(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    //C
    @PostMapping(path = "/categories/")
    public Category createCategory(@RequestBody Category categoryObject){
        System.out.println("Calling createCategory From controller");
        return categoryService.createCategory(categoryObject);

    }
    //R //ALL
    @GetMapping(path = "/categories/")
    public List<Category> getCategories(){
        System.out.println("Calling getCategories From controller ");
        return  categoryService.getCategories();
    }
    //R //one
    @GetMapping(path = "/categories/{categoryId}")
    public Optional<Category> getCategory(@PathVariable Long categoryId){
        System.out.println("Calling getCategory From Controller");
        return categoryService.getCategory(categoryId);
    }
    //Update
    @PutMapping(path = "/categories/{categoryId}")
    public Category updateCategory(@PathVariable Long categoryId, @RequestBody Category category){
        System.out.println("Calling updateCategory From Controller ");
        return categoryService.updateCategory(categoryId,category);
    }
    //Delete
    @DeleteMapping(path = "/categories/{categoryId}")
    public String deleteCategory(@PathVariable Long categoryId){
        System.out.println("Calling deleteCategory From controller");
        return categoryService.deleteCategory(categoryId);
    }

}
