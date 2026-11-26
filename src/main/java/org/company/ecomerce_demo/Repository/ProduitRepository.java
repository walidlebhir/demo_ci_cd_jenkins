package org.company.ecomerce_demo.Repository;

import org.company.ecomerce_demo.Entity.Produit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;


@Repository
public interface ProduitRepository extends JpaRepository<Produit , UUID> {
}
