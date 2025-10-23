/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.gov_peo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.security.authentication.AnonymousAuthenticationToken;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;

import com.example.gov_peo.model.User;
import com.example.gov_peo.repository.UserRepository;

import com.example.gov_peo.config.CustomUserDetails;
/**
 *
 * @author pgoqm
 */
@Controller
public class PagesController {
    
    @Autowired
    private UserRepository userRepo;
    
    @GetMapping("/")
    public String home() {
        return "index"; // loads index.html from templates/
    }
    
//    @GetMapping("/login")
//    public String login(){
//        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
//        if(auth != null && auth.isAuthenticated() && !(auth instanceof AnonymousAuthenticationToken)){
////        if(auth != null && auth.isAuthenticated()){ 
//            return "redirect:/dashboard";
//        }
//        return "login";
//    }
    
    @GetMapping("/dashboard")
    public String index(@AuthenticationPrincipal CustomUserDetails loggedUser, Model model){
//        String username = loggedUser.getUsername();
        User currentUser = userRepo.findById(loggedUser.getId());

        model.addAttribute("username", currentUser.getUsername());
        model.addAttribute("lastname", currentUser.getLastname());
        model.addAttribute("firstname", currentUser.getFirstname());
        model.addAttribute("suffix", currentUser.getSuffix());
        model.addAttribute("role_id", currentUser.getRole().getId());

        model.addAttribute("title","Dashboard | Project Management System (PEO-GOV)");
        return "dashboard";
    }

    @GetMapping("/profile")
    public String profile(@AuthenticationPrincipal CustomUserDetails loggedUserProfile, Model model){
        
        User currentUser = userRepo.findById(loggedUserProfile.getId());
        
        String name = currentUser.getLastname()+", "+currentUser.getFirstname();
        
        model.addAttribute("username", currentUser.getUsername());
        model.addAttribute("password", currentUser.getPassword());
        model.addAttribute("lastname", currentUser.getLastname());
        model.addAttribute("firstname", currentUser.getFirstname());
        model.addAttribute("middlename", currentUser.getMiddlename());
        model.addAttribute("suffix", currentUser.getSuffix());
        model.addAttribute("role_name", currentUser.getRole().getName());
        
        model.addAttribute("title", name+" | Project Management System");
        return "userprofile";
        
    }
    
    
    
}
