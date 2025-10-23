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
@Table(name = "users_logs")
public class UserLogs {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;
    
    @Column(name = "user_id", nullable = true)
    private Integer user_id;
    
    @Column(name = "log_type_id")
    private Integer log_type_id;
    
    @Column(name = "log_action_id")
    private Integer log_action_id;
    
    @Column(name = "log_date_id")
    private Integer log_date_id;
    
    @Column(name = "log_summary_id")
    private Integer log_summary_id;

    @Column(name = "firstname")
    private String firstname;

    @Column(name = "middlename")
    private String middlename;

    @Column(name = "lastname")
    private String lastname;
    
    @Column(name = "suffix")
    private String suffix;
    
    @Column(name = "username")
    private String username;
    
    @Column(name = "password")
    private String password;
    
//    @ManyToOne
    @Column(name = "role_id")
    private Integer role_id;
    
    @Column(name = "created_at")
    private LocalDateTime created_at;
    
    
    
    
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    
    public Integer getUserId() { return user_id; }
    public void setUserId(Integer user_id) { this.user_id = user_id; }

    public Integer getLogTypeId() { return log_type_id; }
    public void setLogTypeId(Integer log_type_id) { this.log_type_id = log_type_id; }

    public Integer getLogActionId() { return log_action_id; }
    public void setLogActionId(Integer log_action_id) { this.log_action_id = log_action_id; }

    public Integer getLogDateId() { return log_date_id; }
    public void setLogDateId(Integer log_date_id) { this.log_date_id = log_date_id; }

    public Integer getLogSummaryId() { return log_summary_id; }
    public void setLogSummaryId(Integer log_summary_id) { this.log_summary_id = log_summary_id; }

    public String getFirstname() { return firstname; }
    public void setFirstname(String firstname) { this.firstname = firstname; }

    public String getMiddlename() { return middlename; }
    public void setMiddlename(String middlename) { this.middlename = middlename; }

    public String getLastname() { return lastname; }
    public void setLastname(String lastname) { this.lastname = lastname; }
    
    public String getSuffix() { return suffix; }
    public void setSuffix(String suffix) { this.suffix = suffix; }
    
    public String getUsername(){ return username; }
    public void setUsername(String username) { this.username = username; }
    
    public String getPassword(){ return password; }
    public void setPassword(String password) { this.password = password; }
    
    public Integer getRoleId() { return role_id; }
    public void setRoleId(Integer role_id) { this.role_id = role_id; }
    
    public LocalDateTime getCreatedAt() { return created_at; }
    public void setCreatedAt(LocalDateTime created_at) { this.created_at = created_at; }
    
}
