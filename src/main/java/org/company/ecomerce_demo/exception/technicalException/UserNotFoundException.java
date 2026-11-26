package org.company.ecomerce_demo.exception.technicalException;

public class UserNotFoundException extends  RuntimeException{
    public UserNotFoundException(String message ){
        super(message);

    }
}
