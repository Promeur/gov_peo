/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.gov_peo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.gov_peo.model.User;
import com.example.gov_peo.model.Contractors;

/**
 *
 * @author pgoqm
 */
public interface ContractorsRepository extends JpaRepository<Contractors, Long> {
    
    Contractors findById(Integer id);
    Contractors findByUser(User user);
    Contractors findByUser_Id(Integer user_id);
    
}
