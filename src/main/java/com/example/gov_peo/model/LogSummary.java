/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.gov_peo.model;

import jakarta.persistence.*;

/**
 *
 * @author pgoqm
 */
@Entity
@Table(name = "log_summary")
public class LogSummary {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(name = "details")
    private String details;
    
    @Column(name = "changed_by")
    private Integer changed_by;
    
    @Column(name = "log_date_id")
    private Integer log_date_id;
    
    @Column(name = "log_type_id")
    private Integer log_type_id;
    
    @Column(name = "log_action_id")
    private Integer log_action_id;
    
    
    public Integer getId(){return id;}
    public void setId(Integer id){this.id = id;}

    public String getDetails(){return details;}
    public void setDetails(String details){this.details=details;}
    
    public Integer getChangedBy(){return changed_by;}
    public void setChangedBy(Integer changed_by){this.changed_by=changed_by;}
    
    public Integer getLogDateId(){return log_date_id;}
    public void setLogDateId(Integer log_date_id){this.log_date_id = log_date_id;}
    
    public Integer getLogTypeId(){return log_type_id;}
    public void setLogTypeId(Integer log_type_id){this.log_type_id = log_type_id;}
    
    public Integer getLogActionId(){return log_action_id;}
    public void setLogActionId(Integer log_action_id){this.log_action_id = log_action_id;}
    
}
