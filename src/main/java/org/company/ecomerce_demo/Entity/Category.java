package org.company.ecomerce_demo.Entity;


import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;

import java.util.Collection;
import java.util.UUID;

@Entity
@Table(name = "category")
@AllArgsConstructor @NoArgsConstructor
@Getter @Setter
@Builder
public class Category {
    @Id
    @UuidGenerator
    @GeneratedValue
    private UUID id ;

    private String name ;
    private String description ;


    // relation with product :

    @OneToMany(mappedBy = "category" , fetch = FetchType.LAZY)
    private Collection<Produit>  products  ;




}
