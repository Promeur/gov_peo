/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.gov_peo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.gov_peo.model.User;

// import java.util.Optional;
/**
 *
 * @author pgoqm
 */
public interface UserRepository extends JpaRepository<User, Long>{
    
    User findById(Integer id);
    User findByUsername(String username);
    User deleteById(Integer id);
    
//    Optional<User> findByUsername(String username);
}
