package org.company.ecomerce_demo.Repository;

import org.company.ecomerce_demo.Entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CategoryRepository extends JpaRepository<Category , UUID> {
    Category findByName(String name );
}
