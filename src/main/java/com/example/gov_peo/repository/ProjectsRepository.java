/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.gov_peo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.gov_peo.model.Projects;

/**
 *
 * @author pgoqm
 */
public interface ProjectsRepository extends JpaRepository<Projects, Long>{
    Projects findById(Integer id);
}
