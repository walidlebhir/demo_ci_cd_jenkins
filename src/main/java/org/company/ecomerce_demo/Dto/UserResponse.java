package org.company.ecomerce_demo.Dto;

import java.util.UUID;

public record UserResponse(
        String message ,
        UUID iduser
) {
}
