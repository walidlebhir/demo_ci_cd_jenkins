package org.company.ecomerce_demo.Dto;

public record UserUpdateRequest(
        String first_name ,
        String last_name ,
        String email  ,
        String phone ,
        String adress

) {
}
