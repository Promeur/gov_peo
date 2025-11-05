/* 
* Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.gov_peo.model;

import jakarta.persistence.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author pgoqm
 */
@Entity
@Table(name = "projects")
public class Projects {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    
    @Column(name = "id")
    private Integer id;
    
    @Column(name = "project_name")
    private String project_name;
    
    @Column(name = "description")
    private String description;
    
    @Column(name = "location")
    private String location;
    
    
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "start_date")
    private LocalDate startDate;
    
    
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "end_date")
    private LocalDate endDate;
    
    @Column(name = "status")
    private String status;
    
    @Column(name = "contractor_id")
    private Integer contractor_id;
    
    @ManyToOne
    @JoinColumn(name = "contractor_id", referencedColumnName = "id", insertable = false, updatable = false)
    private Contractors contractor;
    
    
    
    @Column(name = "created_by")
    private Integer created_by;
    
//    @ManyToOne
//    @JoinColumn(name = "created_by")
//    private User created_by;
    
    @Column(name = "created_at")
    private LocalDateTime created_at;
    
    
    public Integer getId(){return id;}
    public void setId(Integer id){this.id=id;}
    
    public String getProjectName(){return project_name;}
    public void setProjectName(String project_name){this.project_name=project_name;}
    
    public String getDescription(){return description;}
    public void setDescription(String description){this.description=description;}
    
    public String getLocation(){return location;}
    public void setLocation(String location){this.location=location;}
    
    public LocalDate getStartDate(){return startDate;}
    public void setStartDate(LocalDate startDate){this.startDate=startDate;}
    
    public LocalDate getEndDate(){return endDate;}
    public void setEndDate(LocalDate endDate){this.endDate=endDate;}
    
    public String getStatus(){return status;}
    public void setStatus(String status){this.status=status;}
    
    
    
    public Integer getContractorId(){return contractor_id;}
    public void setContractorId(Integer contractor_id){this.contractor_id=contractor_id;}
    
    public Contractors getContractor(){return contractor;}
    public void setContractor(Contractors contractor){this.contractor=contractor;}
    
//    public Integer getCreatedBy(){return created_by;}
//    public void setCreatedBy(Integer created_by){this.created_by=created_by;}
    
    public Integer getCreatedBy(){return created_by;}
    public void setCreatedBy(Integer created_by){this.created_by=created_by;}
    
    public LocalDateTime getCreatedAt(){return created_at;}
    public void setCreatedAt(LocalDateTime created_at){this.created_at=created_at;}
    
}
