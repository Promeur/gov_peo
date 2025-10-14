/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.gov_peo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author pgoqm
 */

@Entity
@Table(name="users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    
    //this will not show up in index.html
    
//    @Column(columnDefinition ="INT")
//    private Integer id;
//    
//    private String lastname;
//    private String firstname;
//    private String middlename;
    
    //so use this
    
    @Column(name = "id")
    private Integer id;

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
    
    @Column(name = "role_id")
    private Integer role_id;
    
    @Column(name = "created_at")
    private LocalDateTime created_at;
    
    
    
    
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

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

//@Entity
//@Table(name="roles")
//public class Roles{
//    
//}
