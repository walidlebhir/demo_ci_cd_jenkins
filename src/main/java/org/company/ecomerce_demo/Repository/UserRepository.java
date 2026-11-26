package org.company.ecomerce_demo.Repository;

import org.company.ecomerce_demo.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User  , UUID> {
    User  findByEmail(String email) ;
}
