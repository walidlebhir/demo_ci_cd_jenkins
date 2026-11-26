package org.company.ecomerce_demo.Services.ServiceImplemtation;

import lombok.extern.slf4j.Slf4j;
import org.company.ecomerce_demo.Dto.CategoryRequest;
import org.company.ecomerce_demo.Entity.Category;
import org.company.ecomerce_demo.Repository.CategoryRepository;
import org.company.ecomerce_demo.Services.CategoryService;
import org.company.ecomerce_demo.exception.BussnesException.CategoryExistException;
import org.company.ecomerce_demo.exception.technicalException.DataBaseConectionException;
import org.company.ecomerce_demo.exception.technicalException.DatabaseException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@Slf4j
public class CategoryServiceImp  implements CategoryService {


    private  final CategoryRepository categoryrepository  ;
    public CategoryServiceImp(
            CategoryRepository categoryrepo
    ){
        this.categoryrepository = categoryrepo ;
    }



    @Override
    @Transactional
    public ResponseEntity<String> CreateNewCategory(CategoryRequest data) {
       try{

           Category categoryexist  = this.categoryrepository.findByName(data.name()) ;
           if(categoryexist != null){
               throw  new CategoryExistException("category exist imposible d'ajouter ") ;

           }
            Category category = Category.builder()
                    .name(data.name())
                    .description(data.description())
                    .build();

            this.categoryrepository.save(category) ;
            return  ResponseEntity.status(HttpStatus.CREATED)
                    .body("category created with sucess");

       }catch (DatabaseException e){
           // debug
           log.info("database exception problemme ");
           throw  new DatabaseException("problemme dans database ") ;

       }
    }

    @Override
    @Transactional(readOnly = true)
    public List<Category> getAllCategory() {

        try{

           return  this.categoryrepository.findAll() ;

        }catch (DataBaseConectionException e ){
            log.info("problemem dans database ");
            throw  new DataBaseConectionException("problemme danns intern");
        }
    }


    // delete category

    @Override
    public ResponseEntity<String> deletecategiry(UUID id) {
        try{
            // suprision resource
            this.categoryrepository.deleteById(id);
            return  ResponseEntity.status(HttpStatus.CREATED)
                    .body("categiry delete with suces ") ;
        }catch (Exception e ){
            log.info("internalm server problemme ");
            throw  new RuntimeException("problemme dans le server ");
        }
    }





}
