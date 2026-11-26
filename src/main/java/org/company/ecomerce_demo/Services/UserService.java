package org.company.ecomerce_demo.Services;

import org.company.ecomerce_demo.Dto.*;
import org.company.ecomerce_demo.Entity.User;

import java.util.List;
import java.util.UUID;

public interface UserService {

    UserResponse CreatedUser(UserRequest userrequest) ;
    DataUserResponse ShowUser(UUID id ) ;
    List<DataUserResponse> GetAllUsers() ;
    UserResponse UpdateDataUser(UserUpdateRequest userdata , UUID id ) ;
    UserResponse deleteUser(UUID id ) ;

}
