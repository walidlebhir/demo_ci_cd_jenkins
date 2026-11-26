package org.company.ecomerce_demo.controllers;


import org.company.ecomerce_demo.Dto.DataUserResponse;
import org.company.ecomerce_demo.Dto.UserRequest;
import org.company.ecomerce_demo.Dto.UserResponse;
import org.company.ecomerce_demo.Dto.UserUpdateRequest;
import org.company.ecomerce_demo.Repository.UserRepository;
import org.company.ecomerce_demo.Services.UserService;
import org.springframework.orm.jpa.persistenceunit.SpringPersistenceUnitInfoRuntimeHints;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private  final UserService userservice ;

    public UserController(
            UserService userservice
    ){
        this.userservice = userservice ;
    }


    @PostMapping("/create/user")
    public UserResponse CreateNewUser(@RequestBody UserRequest datauserrequest ){
        return  this.userservice.CreatedUser(datauserrequest) ;
    }

    @GetMapping("/show/:id")
    public DataUserResponse showuser(@RequestParam UUID id ){
        return  this.userservice.ShowUser(id) ;
    }

    @GetMapping("/get/all")
    public List<DataUserResponse> getAllUsers(){
        return  this.userservice.GetAllUsers() ;
    }

    @PutMapping("/update/:id")
    public  UserResponse UpdateDataUser(@RequestParam UUID id ,  @RequestBody UserUpdateRequest dataupdate ){
        return  this.userservice.UpdateDataUser(dataupdate , id );
    }

    @DeleteMapping("/delete/:id")
    public UserResponse deleteUser(@RequestParam UUID id ){
        return  this.userservice.deleteUser(id);
    }


}
