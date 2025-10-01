package org.lessons.java.spring_la_mia_pizzeria_crud.repository;

import java.util.Optional;

import org.lessons.java.spring_la_mia_pizzeria_crud.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
// import java.util.List;


public interface UserRepository extends JpaRepository<User, Integer> {
    
    public Optional<User> findByUsername(String username);
}
