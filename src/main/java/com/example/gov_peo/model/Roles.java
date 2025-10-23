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
@Table(name = "roles")
public class Roles {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(name = "name")
    private String name;
    
    public Integer getId(){return id;}
    public void setId(Integer id){this.id=id;}
    
    public String getName(){return name;}
    public void setName(String name){this.name=name;}
    
}
