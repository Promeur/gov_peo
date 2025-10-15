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
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.anno

import java.security.SecureRandom;

import com.example.gov_peo.model.User;
import com.example.gov_peo.repository.UserRepository;

import com.example.gov_peo.model.LogDate;
import com.example.gov_peo.repository.LogDateRepository;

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
    private LogDateRepository logdateRepo;
    
    @Autowired
    private PasswordEncoder passEncoder;

    //index.html
    
//    @GetMapping
//    public List<User> getAllUsers(){
//        return repo.findAll();
//    }
    
    //users.html
    
    @GetMapping("/login")
    public String login(){
        return "login";
    }
    
    @GetMapping("/")
    public String home() {
        return "index"; // loads index.html from templates/
    }
    
    //list users
    @GetMapping("/users")
    public String listUsers(Model model){
        model.addAttribute("users", repo.findAll());
        System.out.println("🟢 /users endpoint called");
        return "users";
    }
    
    //show add user form
    @GetMapping("/users/add")
    public String showAddUserForm(Model model){
        model.addAttribute("user", new User());
        return "createuser";
    }
    
    //handle form submission
    @PostMapping("/users/add")
    public String addUser(@ModelAttribute User user, LogDate log_date, Model model){
        
        //username
        String username = generateUsername(user.getFirstname(), user.getLastname());
        
        User existingUser = repo.findByUsername(username);
        if(existingUser != null){
            model.addAttribute("errormessage", "Automated Username Generator detected that the Automated Username Already Exists. Please Manually Enter Your Username");
            model.addAttribute("user", user);
            return "username";
        }
        
        user.setUsername(username);
        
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
        saveLogDate(log_date);
        return "redirect:/users";
    }
    
    @PostMapping("/users/username")
    public String enterUsername(@ModelAttribute User user, LogDate log_date, Model model){
        User existingUser = repo.findByUsername(user.getUsername());
        if (existingUser != null) {
            // Redirect to manual username entry page
            model.addAttribute("user", user);
            model.addAttribute("errormessage",
                    "Auto-generated username already exists. Please enter your own username.");
            return "username";
        }

        // Otherwise, proceed with save
        saveUser(user);
        saveLogDate(log_date);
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
    
    private void saveLogDate(LogDate log_date){
        log_date.setLogDateTime(java.time.LocalDateTime.now());
        log_date.setLogActionId(1);
        log_date.setLogTypeId(1);
        
        logdateRepo.save(log_date);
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
