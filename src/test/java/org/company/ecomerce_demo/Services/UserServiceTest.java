package org.company.ecomerce_demo.Services;


import org.company.ecomerce_demo.Dto.DataUserResponse;
import org.company.ecomerce_demo.Dto.UserRequest;
import org.company.ecomerce_demo.Dto.UserResponse;
import org.company.ecomerce_demo.Dto.UserUpdateRequest;
import org.company.ecomerce_demo.Entity.User;
import org.company.ecomerce_demo.Repository.UserRepository;
import org.company.ecomerce_demo.Services.ServiceImplemtation.UserServicesimp;
import org.company.ecomerce_demo.exception.technicalException.UserNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;


/**
 * on fait test unitaire pour chaqur methode de service
 *
 */

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private   UserRepository userrepository ;

    @InjectMocks
    private UserServicesimp userservice ;


    @Test
    void  TestCreateNewUser(){

        UserRequest userrequest = new UserRequest(
                "walid" ,
                "lebhir" ,
                "walid@gmail.com" ,
                "0704213771" ,
                "kenitra"
        );

        UserResponse userresponse = this.userservice.CreatedUser(userrequest) ;
        assertNotNull(userrequest) ;
        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);

        verify(userrepository).save(captor.capture()) ;

        User savedUser = captor.getValue() ;

        assertEquals(savedUser.getFirst_name() , "walid");
        assertEquals(savedUser.getLast_name() , "lebhir");
        assertEquals(savedUser.getEmail() , "walid@gmail.com");

    }

    // test un fonction pour la recupartion de tout les users
    @Test
    void GetALlusers(){

        // create users :

        User user_a = User.builder()
                .first_name("walid")
                .last_name("lebhir")
                .email("walid@gmail.com")
                .phone("0704213771")
                .addres("kenitra")
                .build();

        User user_b = User.builder()
                .first_name("anas")
                .last_name("alaoui")
                .email("anas@gmail.com")
                .phone("0632147896")
                .addres("casa")
                .build();

        when(userrepository.findAll()).thenReturn(List.of(user_a , user_b)) ;

        List<DataUserResponse> datausers = this.userservice.GetAllUsers();

        // test null and size
        assertNotNull(datausers);
        assertEquals(2 , datausers.size());

        assertEquals("walid" , datausers.get(0).first_name());
        assertEquals("anas" , datausers.get(1).first_name());
        verify(userrepository, times(1)).findAll();


    }

    @Test
    void ShowUser_shouldReturnUser_whenFound() {
        UUID id = UUID.randomUUID();
        User user = User.builder()
                .first_name("walid")
                .last_name("lebhir")
                .email("walid@gmail.com")
                .phone("0704213771")
                .addres("kenitra")
                .build();

        when(userrepository.findById(id)).thenReturn(Optional.of(user));

        DataUserResponse result = userservice.ShowUser(id);

        assertNotNull(result);
        assertEquals("walid", result.first_name());
        assertEquals("lebhir", result.last_name());
        assertEquals("walid@gmail.com", result.email());
        assertEquals("0704213771", result.phone());
        assertEquals("kenitra", result.adress());
        verify(userrepository, times(1)).findById(id);
    }

    @Test
    void ShowUser_shouldThrow_whenNotFound() {
        UUID id = UUID.randomUUID();
        when(userrepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> userservice.ShowUser(id));
        verify(userrepository, times(1)).findById(id);
    }

    @Test
    void UpdateDataUser_shouldUpdateAndReturnResponse_whenFound() {
        UUID id = UUID.randomUUID();
        User existing = User.builder()
                .first_name("old")
                .last_name("oldlast")
                .email("old@gmail.com")
                .phone("0000000000")
                .addres("oldcity")
                .build();

        UserUpdateRequest updateRequest = new UserUpdateRequest(
                "newName",
                "newLast",
                "new@gmail.com",
                "0612345678",
                "rabat"
        );

        when(userrepository.findById(id)).thenReturn(Optional.of(existing));

        UserResponse response = userservice.UpdateDataUser(updateRequest, id);

        assertNotNull(response);
        assertEquals("user update with succes ", response.message());
        assertEquals(existing.getId(), response.iduser());
        verify(userrepository, times(1)).findById(id);
        verify(userrepository, times(1)).save(existing);
        assertEquals("newName", existing.getFirst_name());
        assertEquals("newLast", existing.getLast_name());
        assertEquals("new@gmail.com", existing.getEmail());
        assertEquals("0612345678", existing.getPhone());
        assertEquals("rabat", existing.getAddres());
    }

    @Test
    void UpdateDataUser_shouldThrow_whenNotFound() {
        UUID id = UUID.randomUUID();
        UserUpdateRequest updateRequest = new UserUpdateRequest(
                "newName",
                "newLast",
                "new@gmail.com",
                "0612345678",
                "rabat"
        );

        when(userrepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> userservice.UpdateDataUser(updateRequest, id));
        verify(userrepository, times(1)).findById(id);
        verify(userrepository, never()).save(any(User.class));
    }

    @Test
    void deleteUser_shouldReturnResponse_whenCalled() {
        UUID id = UUID.randomUUID();

        UserResponse response = userservice.deleteUser(id);

        assertNotNull(response);
        assertEquals("user delete with succes ", response.message());
        assertEquals(id, response.iduser());
        verify(userrepository, times(1)).deleteById(id);
    }

}
