/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.gov_peo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
// import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.anno

import org.springframework.security.core.Authentication;
import java.security.SecureRandom;
// import java.time.LocalDate;
import java.time.LocalDateTime;

import com.example.gov_peo.config.CustomUserDetails;

import com.example.gov_peo.model.User;
import com.example.gov_peo.repository.UserRepository;

import com.example.gov_peo.model.Roles;
import com.example.gov_peo.repository.RolesRepository;

import com.example.gov_peo.model.LogDate;
import com.example.gov_peo.repository.LogDateRepository;

import com.example.gov_peo.model.LogSummary;
import com.example.gov_peo.repository.LogSummaryRepository;

import java.util.List;

//@RestController
//@RequestMapping("/api/users")

/**
 *
 * @author pgoqm
 */
@Controller
public class UserController {
    
    @Autowired
    private UserRepository repo;
    
    @Autowired
    private RolesRepository rolesRepo;
    
    @Autowired
    private LogDateRepository logdateRepo;
    
    @Autowired
    private LogSummaryRepository logsummaryRepo;
    
    @Autowired
    private PasswordEncoder passEncoder;

    //index.html
    
//    @GetMapping
//    public List<User> getAllUsers(){
//        return repo.findAll();
//    }
    
    //users.html
    
    
    
    
    
    //list users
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
        
        model.addAttribute("users", repo.findAll());
        model.addAttribute("roles", rolesRepo.findAll());
        System.out.println("🟢 /users endpoint called");
        return "users";
    }
    
    //show add user form
    @GetMapping("/users/add")
    public String showAddUserForm(Model model, Authentication authentication){
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();

        if(userDetails.getRoleId() != 1){
            return "redirect:/users";
        }
        
        model.addAttribute("user", new User());
        model.addAttribute("roles", rolesRepo.findAll());
        return "createuser";
    }
    
    //handle form submission
    @PostMapping("/users/add")
    public String addUser(@ModelAttribute User user, LogDate log_date, LogSummary log_summary, Model model){
        
        //username
        String username = generateUsername(user.getFirstname(), user.getLastname());
        
        String userFullName = "";
        
        User existingUser = repo.findByUsername(username);
        if(existingUser != null){
            model.addAttribute("errormessage", "Automated Username Generator detected that the Automated Username Already Exists. Please Manually Enter Your Username");
            model.addAttribute("user", user);
            return "username";
        }
        
        user.setUsername(username);
        userFullName = user.getLastname() + ", " + user.getFirstname() + " " + user.getMiddlename();
        if(user.getSuffix() != null){
            userFullName = user.getLastname() + ", " + user.getFirstname() + " " + user.getMiddlename() + ", " + user.getSuffix();
        }

        
        
        
        //password
//        String password = "1234";
//        
//        String hashPass = passEncoder.encode(password);
//        user.setPassword(hashPass);
//        
//        //timestamp
//        user.setCreatedAt(java.time.LocalDateTime.now());
//        
//        repo.save(user);
//        
//        System.out.println(username + "/" + password);

        saveUser(user);
        saveAddUserLogs(log_date, log_summary, userFullName, username);
        
        return "redirect:/users";
    }
    
    @PostMapping("/users/username")
    public String enterUsername(@ModelAttribute User user, LogDate log_date, LogSummary log_summary, Model model){
        String username = user.getUsername();
        String userFullName = "";
        User existingUser = repo.findByUsername(user.getUsername());
        if (existingUser != null) {
            // Redirect to manual username entry page
            model.addAttribute("user", user);
            model.addAttribute("errormessage",
                    "Auto-generated username already exists. Please enter your own username.");
            return "username";
        }
        
        user.setUsername(username);
        userFullName = user.getLastname() + ", " + user.getFirstname() + " " + user.getMiddlename();
        if(user.getSuffix() != null){
            userFullName = user.getLastname() + ", " + user.getFirstname() + " " + user.getMiddlename() + ", " + user.getSuffix();
        }

        // Otherwise, proceed with save
        saveUser(user);
        saveAddUserLogs(log_date, log_summary, userFullName, username);
        return "redirect:/users";
    }
    
    private void saveUser(User user){
        String password = "1234";
        String hashPass = passEncoder.encode(password);
        user.setPassword(hashPass);       
        //timestamp
        user.setCreatedAt(java.time.LocalDateTime.now());
        
        repo.save(user);
        
        System.out.println(user.getUsername() + "/" + password);
    }
    
    private void saveAddUserLogs(LogDate log_date, LogSummary log_summary, String fullname, String username){
        LocalDateTime logDateTime = java.time.LocalDateTime.now();

        log_date.setLogDateTime(logDateTime);
        log_date.setLogActionId(1);
        log_date.setLogTypeId(1);
        
        logdateRepo.save(log_date);
        
        log_summary.setLogDateId(log_date.getId());
        log_summary.setLogActionId(1);
        log_summary.setLogTypeId(1);
        log_summary.setDetails("Added user "+username+" ("+fullname+")");
        
        logsummaryRepo.save(log_summary);

        // LocalDateTime logDateTimeId = logdateRepo.findByDateTime(logDateTime).getId();

    }
    
    private String generateUsername(String firstname, String lastname){
        return (lastname + firstname + "_peo").toLowerCase().replaceAll("\\s+","");
    }
    
    private String generateRandomPassword(int length){
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*";
        SecureRandom random = new SecureRandom();
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i<length; i++){
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        return sb.toString();
    }
    
}
