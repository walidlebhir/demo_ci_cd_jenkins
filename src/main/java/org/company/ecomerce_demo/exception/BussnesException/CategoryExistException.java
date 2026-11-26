package org.company.ecomerce_demo.exception.BussnesException;

public class CategoryExistException extends  RuntimeException{
    public CategoryExistException(String message ){
        super(message);

    }
}
