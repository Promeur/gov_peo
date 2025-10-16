/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.gov_peo.config;

import com.example.gov_peo.model.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.Collection;
import java.util.Collections;

/**
 *
 * @author pgoqm
 */
public class CustomUserDetails implements UserDetails {
    
    private User user;
    
    public CustomUserDetails(User user){
        this.user = user;
    }
    
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities(){
        return Collections.emptyList();
    }

    @Override
    public String getPassword(){
        return user.getPassword();
    }
    
    @Override
    public String getUsername(){
        return user.getUsername();
    }
    
    public String getLastname(){
        return user.getLastname();
    }
    public String getFirstname(){
        return user.getFirstname();
    }
    
    @Override
    public boolean isAccountNonExpired(){ return true; }
    @Override
    public boolean isAccountNonLocked(){ return true; }
    @Override
    public boolean isCredentialsNonExpired(){ return true; }
    @Override
    public boolean isEnabled(){ return true; }
    
}
