package org.company.ecomerce_demo.exception;


import org.apache.coyote.Response;
import org.company.ecomerce_demo.exception.BussnesException.CategoryExistException;
import org.company.ecomerce_demo.exception.technicalException.DataBaseConectionException;
import org.company.ecomerce_demo.exception.technicalException.DatabaseException;
import org.company.ecomerce_demo.exception.technicalException.ResourceNotFoundException;
import org.company.ecomerce_demo.exception.technicalException.UserNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalException {

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<String> HandelUserNotFound(UserNotFoundException ex ){
        return   ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());

    }


    // exception database
    @ExceptionHandler(DataBaseConectionException.class)
    public ResponseEntity<String> HandelDataBaseException(DataBaseConectionException ex){
        return ResponseEntity.
                status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("database conection erreur ") ;

    }

    @ExceptionHandler(DatabaseException.class)
    public ResponseEntity<Map<String , String>> HandelDataBaseErreur(DatabaseException e ){

        Map<String , String> mapMessage = new HashMap<>() ;
        mapMessage.put("message" , "dataabse exception trsaction ");
        return  ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(
                    mapMessage
                );
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<String> HandelResourceNotFoundException(ResourceNotFoundException e){
        return  ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("exception resource not found ") ;

    }

    @ExceptionHandler(CategoryExistException.class)
    public ResponseEntity<String> HandelCategoryExistException(CategoryExistException exceprion ){
        return  ResponseEntity.status(HttpStatus.CONFLICT)
                .body("category existe exception ") ;
    }
}
