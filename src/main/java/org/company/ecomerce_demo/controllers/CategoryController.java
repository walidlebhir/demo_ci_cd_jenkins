package org.company.ecomerce_demo.controllers;


import org.apache.catalina.LifecycleState;
import org.company.ecomerce_demo.Dto.CategoryRequest;
import org.company.ecomerce_demo.Entity.Category;
import org.company.ecomerce_demo.Repository.CategoryRepository;
import org.company.ecomerce_demo.Services.CategoryService;
import org.hibernate.boot.jaxb.mapping.spi.JaxbUuidGeneratorImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;


@RestController
@RequestMapping("/api/category")
public class CategoryController {

    private  final CategoryService categoryservice ;

    public CategoryController(
            CategoryService categoryservice
    ){
        this.categoryservice = categoryservice ;
    }


    @PostMapping("/create")
    public ResponseEntity<String> createnewcategory(@RequestBody CategoryRequest datarequest ){
        return  this.categoryservice.CreateNewCategory(datarequest) ; 
    }

     @GetMapping("/get/all")
     public List<Category> getALlCategory(){
        return  this.categoryservice.getAllCategory() ;
     }

     @DeleteMapping("/dleete/{id}")
    public ResponseEntity<String> deleteCatgory(@RequestParam UUID id ){
        return  this.categoryservice.deletecategiry(id) ;
     }
}
