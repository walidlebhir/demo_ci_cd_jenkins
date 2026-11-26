package org.company.ecomerce_demo.Entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "users")
@AllArgsConstructor @NoArgsConstructor
@Getter @Setter
@Builder
public class User {

    @Id
    @UuidGenerator
    @GeneratedValue
    private UUID id ;

    @Column(name = "first_name")
    private String first_name ;

    @Column(name = "last_name")
    private String last_name ;

    @Column(name = "email")
    private String email ;

    @Column(name = "phone")
    private String phone ;

    @Column(name = "addres")
    private String addres ;

    @CreationTimestamp
    private LocalDateTime createdAt ;


    // relation with order :

    @OneToMany(mappedBy = "user" , fetch = FetchType.LAZY)
    private List<Order> orders ;


}
