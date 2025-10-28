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
@Table(name = "contractors_logs")
public class ContractorsLogs {
    
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    
    @Column(name = "id")
    private Integer id;
    
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    
    @Column(name = "contractor_id")
    private Integer contractor_id;
    
    @Column(name = "log_type_id")
    private Integer log_type_id;
    
    @Column(name = "log_action_id")
    private Integer log_action_id;
    
    @Column(name = "log_date_id")
    private Integer log_date_id;
    
    @Column(name = "log_summary_id")
    private Integer log_summary_id;
    
    @Column(name = "contractor_name")
    private String contractor_name;
    
    @Column(name = "contact_person")
    private String contact_person;
    
    @Column(name = "contact_number")
    private Long contact_number;
    
    @Column(name = "email")
    private String email;
    
    @Column(name = "address")
    private String address;
    
    @Column(name = "created_at")
    private LocalDateTime created_at;
    
    
    public Integer getId(){return id;}
    public void setId(Integer id){this.id=id;}
    
    public User getUser(){return user;}
    public void setUser(User user){this.user=user;}
    
    public Integer getContractorId(){return contractor_id;}
    public void setContractorId(Integer contractor_id){this.contractor_id=contractor_id;}
    
     public Integer getLogTypeId() { return log_type_id; }
    public void setLogTypeId(Integer log_type_id) { this.log_type_id = log_type_id; }

    public Integer getLogActionId() { return log_action_id; }
    public void setLogActionId(Integer log_action_id) { this.log_action_id = log_action_id; }

    public Integer getLogDateId() { return log_date_id; }
    public void setLogDateId(Integer log_date_id) { this.log_date_id = log_date_id; }

    public Integer getLogSummaryId() { return log_summary_id; }
    public void setLogSummaryId(Integer log_summary_id) { this.log_summary_id = log_summary_id; }
    
    public String getContractorName(){return contractor_name;}
    public void setContractorName(String contractor_name){this.contractor_name=contractor_name;}
    
    public String getContactPerson(){return contact_person;}
    public void setContactPerson(String contact_person){this.contact_person=contact_person;}
    
    public Long getContactNumber(){return contact_number;}
    public void setContactNumber(Long contact_number){this.contact_number=contact_number;}
    
    public String getEmail(){return email;}
    public void setEmail(String email){this.email=email;}
    
    public String getAddress(){return address;}
    public void setAddress(String address){this.address=address;}
    
    public LocalDateTime getCreatedAt(){return created_at;}
    public void setCreatedAt(LocalDateTime created_at){this.created_at=created_at;}
    
    
}
