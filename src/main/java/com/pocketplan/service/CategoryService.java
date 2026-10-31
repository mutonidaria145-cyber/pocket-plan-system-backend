package com.pocketplan.service;


import com.pocketplan.model.Category;
import com.pocketplan.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public String save(Category category) {
        categoryRepository.save(category);
        return "Category saved successfully";
    }

    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    public Optional<Category> findById(UUID id) {
        return categoryRepository.findById(id);
    }

    public String update(UUID id, Category updatedCategory) {
        Optional<Category> existing = categoryRepository.findById(id);
        if (existing.isPresent()) {
            Category category = existing.get();
            category.setName(updatedCategory.getName());
            categoryRepository.save(category);
            return "Category updated successfully";
        } else {
            return "The category with that id does not exist";
        }
    }

    public String delete(UUID id) {
        if (categoryRepository.existsById(id)) {
            categoryRepository.deleteById(id);
            return "Category deleted successfully";
        } else {
            return "The category with that id does not exist";
        }
    }

    public List<Category> findUnused() {
        return categoryRepository.findUnused();
    }
}