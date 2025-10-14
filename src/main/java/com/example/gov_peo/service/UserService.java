/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.gov_peo.service;

import com.example.gov_peo.model.User;//User.java
import com.example.gov_peo.repository.UserRepository;//UserRepository.java
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
/**
 *
 * @author pgoqm
 */
@Service
public class UserService {
    
    @Autowired
    private UserRepository repo;
    
    public boolean usernameExists(String username){
        return repo.findByUsername(username)!=null;
    }
    
    public void saveUser(User user){
        repo.save(user);
    }
    
    public User getUserByUsername(String username){
        return repo.findByUsername(username);
    }
    
}
