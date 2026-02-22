/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.gov_peo.repository;

import com.example.gov_peo.model.LogDate;
import org.springframework.data.jpa.repository.JpaRepository;
// import java.time.LocalDateTime;

/**
 *
 * @author pgoqm
 */

public interface LogDateRepository extends JpaRepository<LogDate, Long>{
//   LogDate findByDateTime(LocalDateTime log_datetime);
}

//public class LogDateRepository {
//    
//}
