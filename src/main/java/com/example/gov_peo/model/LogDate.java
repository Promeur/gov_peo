/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.gov_peo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 *
 * @author pgoqm
 */

@Entity
@Table(name = "log_date")
public class LogDate {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(name = "log_datetime")
    private LocalDateTime log_datetime;
    
    @Column(name = "log_type_id")
    private Integer log_type_id;
    
    @Column(name = "log_action_id")
    private Integer log_action_id;
    
    
    public Integer getId(){return id;}
    public void setId(Integer id){this.id = id;}
    
    public LocalDateTime getLogDateTime(){return log_datetime;}
    public void setLogDateTime(LocalDateTime log_datetime){this.log_datetime = log_datetime;}
    
    public Integer getLogTypeId(){return log_type_id;}
    public void setLogTypeId(Integer log_type_id){this.log_type_id = log_type_id;}

    public Integer getLogActionId(){return log_action_id;}
    public void setLogActionId(Integer log_action_id){this.log_action_id = log_action_id;}
}
