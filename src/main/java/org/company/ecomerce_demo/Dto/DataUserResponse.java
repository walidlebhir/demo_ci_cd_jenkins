package org.company.ecomerce_demo.Dto;

import java.util.UUID;

public record DataUserResponse(
        UUID id ,
        String first_name ,
        String last_name ,
        String email ,
        String phone ,
        String adress

) {
}
