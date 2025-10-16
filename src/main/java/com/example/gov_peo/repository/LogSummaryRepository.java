/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.gov_peo.repository;

import com.example.gov_peo.model.LogSummary;
import org.springframework.data.jpa.repository.JpaRepository;
/**
 *
 * @author pgoqm
 */
public interface LogSummaryRepository extends JpaRepository<LogSummary, Long>{
    
}
