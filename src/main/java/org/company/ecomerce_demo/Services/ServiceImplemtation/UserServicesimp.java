package org.company.ecomerce_demo.Services.ServiceImplemtation;


import lombok.extern.slf4j.Slf4j;
import org.company.ecomerce_demo.Dto.*;
import org.company.ecomerce_demo.Entity.User;
import org.company.ecomerce_demo.Repository.UserRepository;
import org.company.ecomerce_demo.Services.UserService;
import org.company.ecomerce_demo.exception.technicalException.DataBaseConectionException;
import org.company.ecomerce_demo.exception.technicalException.DatabaseException;
import org.company.ecomerce_demo.exception.technicalException.UserNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@Slf4j
public class UserServicesimp implements UserService {

    private final UserRepository userrepository ;

    public UserServicesimp(
            UserRepository userrepository
    ){
        this.userrepository = userrepository ;
    }

    @Override
    public UserResponse CreatedUser(UserRequest userrequest) {
        //create new user

        try{
            User newuser = User.builder()
                    .first_name(userrequest.first_name())
                    .last_name(userrequest.last_name())
                    .email(userrequest.email())
                    .phone(userrequest.phone())
                    .addres(userrequest.adress())
                    .build();

            this.userrepository.save(newuser) ;
            return  new UserResponse(
                    "User created with succes " ,
                    newuser.getId()
            );

        }catch (Exception e ){
            System.out.println("Exception "+e.getMessage());
            throw  new RuntimeException("exception : "+e.getMessage()) ;

        }
    }

    @Override
    public DataUserResponse ShowUser(UUID id) {
        User user = this.userrepository.findById(id).orElseThrow(()->new UserNotFoundException("user not found ")) ;
        return  new  DataUserResponse(
                user.getId() ,
                user.getFirst_name() ,
                user.getLast_name() ,
                user.getEmail() ,
                user.getPhone() ,
                user.getAddres()
        );
    }

    @Override
    public List<DataUserResponse> GetAllUsers() {

        List<User>  users = this.userrepository.findAll() ;
        List<DataUserResponse> dataresponse = new ArrayList<>() ;
        for(User user : users){
            dataresponse.add(
                    new DataUserResponse(
                            user.getId() ,
                            user.getFirst_name() ,
                            user.getLast_name() ,
                            user.getEmail() ,
                            user.getPhone() ,
                            user.getAddres()
                    )
            );

        }

        return dataresponse ;
    }



    @Override
    @Transactional
    public UserResponse UpdateDataUser(UserUpdateRequest userdata , UUID id ) {
        try{
            User user = this.userrepository.findById(id).orElseThrow(
                    ()-> new UserNotFoundException("user not found exception ")
            );

            user.setFirst_name(userdata.first_name());
            user.setLast_name(userdata.last_name());
            user.setEmail(userdata.email());
            user.setAddres(userdata.adress());
            user.setPhone(userdata.phone());

            this.userrepository.save(user) ;
            return  new UserResponse(
                    "user update with succes " ,
                    user.getId()
            );
        }catch (DataBaseConectionException e ){
            System.out.println("debug erreur "+e.getMessage()) ;
            throw new DataBaseConectionException("database connection erreur ") ;

        }
    }

    @Override
    @Transactional
    public UserResponse deleteUser(UUID id) {

        try {

            this.userrepository.deleteById(id);
            return  new UserResponse(
                    "user delete with succes " ,
                    id
            );

        }catch (DatabaseException e ){
            log.info("database exception erreur ");
            throw  new DatabaseException("problemme dans database ") ;

        }


    }

}
