package org.company.ecomerce_demo.Entity;


import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.ManyToAny;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "produit")
@AllArgsConstructor @NoArgsConstructor
@Getter @Setter
@Builder
public class Produit {

    @Id
    @UuidGenerator
    @GeneratedValue
    private UUID id ;

    private String name ;
    private String description ;
    private double prix ;

    private int stock ;
    private  String imageurl ;

    @CreationTimestamp
    private LocalDateTime CreatedAt ;

    @UpdateTimestamp
    private  LocalDateTime updatedAt  ;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category ;


}
