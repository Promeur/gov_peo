/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.gov_peo.controller;

// import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

// import org.springframework.security.authentication.AnonymousAuthenticationToken;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
// import org.springframework.security.core.Authentication;
// import org.springframework.security.core.context.SecurityContextHolder;
// import org.springframework.security.core.userdetails.UserDetails;

// import com.example.gov_peo.model.User;
// import com.example.gov_peo.repository.UserRepository;

import com.example.gov_peo.model.Roles;
import com.example.gov_peo.repository.RolesRepository;

import com.example.gov_peo.model.Projects;
import com.example.gov_peo.repository.ProjectsRepository;

import com.example.gov_peo.model.Contractors;
import com.example.gov_peo.repository.ContractorsRepository;

import com.example.gov_peo.config.CustomUserDetails;
/**
 *
 * @author pgoqm
 */
@Controller
public class PagesController {
    
    @Autowired
    private UserRepository userRepo;
    
    @Autowired
    private RolesRepository rolesRepo;
    
    @Autowired
    private ProjectsRepository projectsRepo;
    
    @Autowired
    private ContractorsRepository contractorRepo;
    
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
    
    @GetMapping("/users")
    public String listUsers(Model model, Authentication authentication){
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        
        switch(userDetails.getRoleId()){
            case 2:
                return "redirect:/dashboard";
            case 3:
                return "redirect:/dashboard";
//                break;
            default:
                break;
        }

        // if(userDetails.getRoleId() != 1 || userDetails.getRoleId() != 4){
        //     return "redirect:/dashboard";
        // }else if(userDetails.getRoleId() != 4){
        //     return "redirect:/dashboard";
        // }
        
        
        
        
        model.addAttribute("users", userRepo.findAll());
//        model.addAttribute("roles", userRepo.getRole().getName());
        model.addAttribute("title", "Users List | Project Management System");
        
        User currentUser = userRepo.findById(userDetails.getId());
        
        model.addAttribute("username", currentUser.getUsername());
        model.addAttribute("lastname", currentUser.getLastname());
        model.addAttribute("firstname", currentUser.getFirstname());
        model.addAttribute("suffix", currentUser.getSuffix());
        model.addAttribute("role_id", currentUser.getRole().getId());
        
        System.out.println("🟢 /users endpoint called");
        return "users";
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
        
        model.addAttribute("role_id", currentUser.getRole().getId());
        model.addAttribute("title", name+" | Project Management System");
        return "userprofile";
        
    }
    
    @GetMapping("/contractors")
    public String contractors(@AuthenticationPrincipal CustomUserDetails loggedInUser, Model model){
        
        model.addAttribute("contractors", contractorRepo.findAll());
        
        model.addAttribute("username", loggedInUser.getUsername());
        model.addAttribute("lastname", loggedInUser.getLastname());
        model.addAttribute("firstname", loggedInUser.getFirstname());
        model.addAttribute("suffix", loggedInUser.getSuffix());
        model.addAttribute("role_id", loggedInUser.getRoleId());
        
        return "contractors";
        
    }
    
    @GetMapping("/projects")
    public String projects(@AuthenticationPrincipal CustomUserDetails loggedInUser, Model model){
        
        switch(loggedInUser.getRoleId()){
            case 2:
                return "redirect:/dashboard?unauthorizedaccess";
//            case 4:
//                return "redirect:/dashboard?unauthorizedaccess";
            default:
                break;
        }
        
        model.addAttribute("projects", projectsRepo.findAll());
        model.addAttribute("title", "Projects | Project Management System");
        
        model.addAttribute("username", loggedInUser.getUsername());
        model.addAttribute("lastname", loggedInUser.getLastname());
        model.addAttribute("firstname", loggedInUser.getFirstname());
        model.addAttribute("suffix", loggedInUser.getSuffix());
        model.addAttribute("role_id", loggedInUser.getRoleId());
        
        return "projects";
        
    }
    
    
    
}
