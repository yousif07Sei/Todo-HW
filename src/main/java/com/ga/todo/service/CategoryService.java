package com.ga.todo.service;

import com.ga.todo.exception.InformationExistException;
import com.ga.todo.exception.InformationNotFoundException;
import com.ga.todo.model.Category;
import com.ga.todo.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

public class CategoryService {
    private CategoryRepository categoryRepository;

    @Autowired
    public void setCategoryRepository(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }
    public Category createCategory(@RequestBody Category categoryObject){
        System.out.println("Calling createCategory Service ==>");
       Category category = categoryRepository.findByName(categoryObject.getName());
        if(category != null){
            throw new InformationExistException("category with the name " + category.getName() +
                    "already exists  ");
        }
        else{
              return categoryRepository.save(categoryObject);
            }
        }
        public List<Category> getCategories(){
            System.out.println("Calling getCategories Service ==>");
            return  categoryRepository.findAll();
        }
        public Optional<Category> getCategory(Long categoryId){
            System.out.println("Calling getCategory Service  ==>");
            Optional<Category> category = categoryRepository.findById(categoryId);
            if (category.isPresent()){
                return category;
            }
            else {
                throw  new InformationNotFoundException("Category with the Id " + categoryId + "does not exists");
            }

        }
        public  Category updateCategory(Long categoryId , @RequestBody Category categoryObject){

            System.out.println("Calling updateCategory Service ==>");
            Optional<Category> category = categoryRepository.findById(categoryId);
            if (category.isPresent()){
                Category updateCategory = category.get();
                updateCategory.setName(categoryObject.getName());
                updateCategory.setDescription(categoryObject.getDescription());
                return categoryRepository.save(updateCategory);
            }else {
                throw  new InformationNotFoundException("Category with Id " + categoryId + " not found ");
            }

        }

        public String deleteCategory(Long categoryId){
            System.out.println("Calling deleteCategory Service ==>");

            Optional<Category> category = categoryRepository.findById(categoryId);
            if (category.isPresent()){
                categoryRepository.delete(category.get());
                return "Category Deleted";
            }
            else{
                throw new InformationNotFoundException("Category with Id " + categoryId + " not found ");
            }

        }


    }


