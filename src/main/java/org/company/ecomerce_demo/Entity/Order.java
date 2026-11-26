package org.company.ecomerce_demo.Entity;


import jakarta.persistence.*;
import lombok.*;
import org.company.ecomerce_demo.Entity.Enum.Status;

import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "orders")
@AllArgsConstructor @NoArgsConstructor
@Getter @Setter
@Builder
public class Order {

    @Id
    @UuidGenerator
    @GeneratedValue
    private UUID id ;


    private LocalDateTime orderdate ;
    private Status status ;
    private double totale_amount ;
    private String shipping_adress ;


    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user ;



}
