package org.company.ecomerce_demo.Services;

import org.company.ecomerce_demo.Dto.CategoryRequest;
import org.company.ecomerce_demo.Entity.Category;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Map;
import java.util.UUID;

public interface CategoryService {

    ResponseEntity<String> CreateNewCategory(CategoryRequest data ) ;
    List<Category> getAllCategory();
    ResponseEntity<String> deletecategiry(UUID id );

}
