/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.gov_peo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
// import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.anno

import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import java.security.SecureRandom;
// import java.time.LocalDate;
import java.time.LocalDateTime;

import com.example.gov_peo.config.CustomUserDetails;

import com.example.gov_peo.model.User;
import com.example.gov_peo.repository.UserRepository;

import com.example.gov_peo.model.Contractors;
import com.example.gov_peo.repository.ContractorsRepository;

import com.example.gov_peo.model.Roles;
import com.example.gov_peo.repository.RolesRepository;

import com.example.gov_peo.model.LogDate;
import com.example.gov_peo.repository.LogDateRepository;

import com.example.gov_peo.model.LogSummary;
import com.example.gov_peo.repository.LogSummaryRepository;

import com.example.gov_peo.model.UserLogs;
import com.example.gov_peo.repository.UserLogsRepository;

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
    private ContractorsRepository contractorRepo;
    
    @Autowired
    private RolesRepository rolesRepo;
    
    @Autowired
    private LogDateRepository logdateRepo;
    
    @Autowired
    private LogSummaryRepository logsummaryRepo;
    
    @Autowired
    private UserLogsRepository userlogsRepo;
    
    @Autowired
    private PasswordEncoder passEncoder;

    //index.html
    
//    @GetMapping
//    public List<User> getAllUsers(){
//        return repo.findAll();
//    }
    
    //users.html
    
    
    
    
    
    //list users
//    @GetMapping("/users")
//    public String listUsers(Model model, Authentication authentication){
//        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
//        
//        switch(userDetails.getRoleId()){
//            case 2:
//                return "redirect:/dashboard";
//            case 3:
//                return "redirect:/dashboard";
////                break;
//            default:
//                break;
//        }
//
//        // if(userDetails.getRoleId() != 1 || userDetails.getRoleId() != 4){
//        //     return "redirect:/dashboard";
//        // }else if(userDetails.getRoleId() != 4){
//        //     return "redirect:/dashboard";
//        // }
//        
//        model.addAttribute("users", repo.findAll());
//        model.addAttribute("roles", rolesRepo.findAll());
//        model.addAttribute("title", "Users List | Project Management System");
//        
//        System.out.println("🟢 /users endpoint called");
//        return "users";
//    }
    
    //show add user form
    @GetMapping("/users/add")
    public String showAddUserForm(Model model, Authentication authentication){

        model.addAttribute("user", new User());
        model.addAttribute("roles", rolesRepo.findAll());
        return "createuser";
    }
    
    //handle form submission
    @PostMapping("/users/add")
<<<<<<< Updated upstream
    public String addUser(@ModelAttribute User user, LogDate log_date, LogSummary log_summary, UserLogs user_logs, Model model, Authentication authentication){
=======
    public String addUser(@ModelAttribute User user, LogDate log_date, LogSummary log_summary, Model model, Authentication authentication){
>>>>>>> Stashed changes
        
        
        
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

        saveUser(user);
<<<<<<< Updated upstream
        saveAddUserLogs(user, log_date, log_summary, user_logs, userFullName, username, authentication);
=======
        saveAddUserLogs(user, log_date, log_summary, userFullName, username, authentication);
>>>>>>> Stashed changes
        
        return "redirect:/users";
    }
    
    @PostMapping("/users/username")
<<<<<<< Updated upstream
    public String enterUsername(@ModelAttribute User user, LogDate log_date, LogSummary log_summary, UserLogs user_logs, Model model, Authentication authentication){
=======
    public String enterUsername(@ModelAttribute User user, LogDate log_date, LogSummary log_summary, Model model, Authentication authentication){
>>>>>>> Stashed changes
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
<<<<<<< Updated upstream
        saveAddUserLogs(user, log_date, log_summary, user_logs, userFullName, username, authentication);
=======
        saveAddUserLogs(user, log_date, log_summary, userFullName, username, authentication);
>>>>>>> Stashed changes
        return "redirect:/users";
    }
    
    @GetMapping("/profile/edit")
    public String editProfileForm(@AuthenticationPrincipal CustomUserDetails loggedInUser, Model model){
        
        model.addAttribute("id", loggedInUser.getId());
        
        User currentUser = repo.findById(loggedInUser.getId());
        
        model.addAttribute("username", currentUser.getUsername());
        model.addAttribute("lastname", currentUser.getLastname());
        model.addAttribute("firstname", currentUser.getFirstname());
        model.addAttribute("middlename", currentUser.getMiddlename());
        model.addAttribute("suffix", currentUser.getSuffix());
        
        model.addAttribute("role_id", currentUser.getRole().getId());
//        model.addAttribute("role_name", loggedInUser.getRoleName());
        
        model.addAttribute("user", currentUser);
        return "editprofile";
        
    }
    
    @PostMapping("/profile/edit")
    public String editProfile(
            @AuthenticationPrincipal CustomUserDetails loggedInUser, 
            @ModelAttribute("user") User updatedUser,
            LogDate log_date, 
            LogSummary log_summary, 
            UserLogs user_logs, 
            RedirectAttributes redirectAttributes){
        
        User currentUser = repo.findById(loggedInUser.getId());
        
        String username = updatedUser.getUsername();
        String fullname = updatedUser.getLastname() + ", " + updatedUser.getFirstname() + " " + updatedUser.getMiddlename();
        if(updatedUser.getSuffix() != null){
            fullname = updatedUser.getLastname() + ", " + updatedUser.getFirstname() + " " + updatedUser.getMiddlename() + ", " + updatedUser.getSuffix();
        }
        String details = loggedInUser.getRoleName()+" "+loggedInUser.getUsername()+" edited their basic user information. ("+fullname+")";
//        String details = "Edited User "+
        
        currentUser.setUsername(username);
        currentUser.setLastname(updatedUser.getLastname());
        currentUser.setFirstname(updatedUser.getFirstname());
        currentUser.setMiddlename(updatedUser.getMiddlename());
        currentUser.setSuffix(updatedUser.getSuffix());
        
        
        
        try{
            repo.save(currentUser);
            saveEditCurrentUserLogs(
                    currentUser, 
                    log_date, 
                    log_summary, 
                    user_logs, 
//                    fullname, 
//                    username, 
                    details, 
                    loggedInUser
            );
            return "redirect:/profile?success";
        }catch(Exception e){
            redirectAttributes.addFlashAttribute("error", "An Error Occurred!");
            return "redirect:/profile/edit?error";
        }
        
    }
    
    @GetMapping("/profile/password")
    public String editPasswordForm(@AuthenticationPrincipal CustomUserDetails loggedInUser, Model model){
        
        User currentUser = repo.findById(loggedInUser.getId());
        
        model.addAttribute("user", currentUser);
        
        
        model.addAttribute("title", "Change Password");
        
        return "editpassword";
        
    }
    
    @PostMapping("/profile/password")
    public String editPassword(
            @AuthenticationPrincipal CustomUserDetails loggedInUser,
            @ModelAttribute("user") User updatedUser,
            LogDate log_date, 
            LogSummary log_summary, 
            UserLogs user_logs,
            RedirectAttributes redirectAttributes){
        
        User currentUser = repo.findById(loggedInUser.getId());
        String username = currentUser.getUsername();
        String fullname = currentUser.getLastname() + ", " + currentUser.getFirstname() + " " + currentUser.getMiddlename();
        if(updatedUser.getSuffix() != null){
            fullname = currentUser.getLastname() + ", " + currentUser.getFirstname() + " " + currentUser.getMiddlename() + ", " + currentUser.getSuffix();
        }
        String details = currentUser.getRole().getName()+" "+username+" changed their password ("+fullname+")";
        
        String hashEditedPass = passEncoder.encode(updatedUser.getPassword());
        
        currentUser.setPassword(hashEditedPass);
        
        try{
            repo.save(currentUser);
            saveEditCurrentUserLogs(
                    currentUser, 
                    log_date, 
                    log_summary, 
                    user_logs, 
//                    fullname, 
//                    username, 
                    details, 
                    loggedInUser
            );
            return "redirect:/profile?passwordchangesuccess";
        }catch(Exception e){
            redirectAttributes.addFlashAttribute("error", "Invalid Password");
            return "redirect:/profile/password?error";
        }
        
    }
    
    @GetMapping("/users/view/{id}")
    public String viewUser(@AuthenticationPrincipal CustomUserDetails loggedInUser, @PathVariable("id") Integer id, Model model){
        
        if(id == loggedInUser.getId()){
            return "redirect:/profile";
        }
        
        User viewUser = repo.findById(id);
//        Contractors contractorInfo = contractorRepo.findByUser_Id(id);
        
        if(viewUser == null){
            return "redirect:/users?error=notfound";
        }
        
        if(contractorRepo.findAllByUser_Id(id) != null){
//            Contractors contractorInfo = contractorRepo.findByUser_Id(id);
            model.addAttribute("contractor", contractorRepo.findAllByUser_Id(id));
        }
        
        model.addAttribute("roleName", viewUser.getRole().getName());
        model.addAttribute("viewUser", viewUser);
        return "viewuser";
        
    }
    
    @GetMapping("/users/edit/{id}")
    public String editUserForm(@PathVariable("id") Integer id, Model model){
        
        User editUser = repo.findById(id);
        if(editUser == null){
            return "redirect:/users?error=notfound";
        }
//        Roles roles = rolesRepo.findAll();
        
        model.addAttribute("id", editUser.getId());
        model.addAttribute("username", editUser.getUsername());
        model.addAttribute("lastname", editUser.getLastname());
        model.addAttribute("firstname", editUser.getFirstname());
        model.addAttribute("middlename", editUser.getMiddlename());
        model.addAttribute("suffix", editUser.getSuffix());
        model.addAttribute("roleName", editUser.getRole().getName());
        model.addAttribute("roles", rolesRepo.findAll());
        model.addAttribute("editUser", editUser);
        return "edituser";
        
    }
    
    @PostMapping("/users/edit/{id}")
    public String editUser(
            @AuthenticationPrincipal CustomUserDetails loggedInUser,
            @PathVariable("id") Integer id,
            @ModelAttribute("editUser") User editedUser,
            RedirectAttributes redirectAttributes){
        
        User updatedUser = repo.findById(editedUser.getId());
        String username = updatedUser.getUsername();
        String userRole = updatedUser.getRole().getName();
        String fullname = updatedUser.getLastname() + ", " + updatedUser.getFirstname() + " " + updatedUser.getMiddlename();
        if(updatedUser.getSuffix() != null){
            fullname = updatedUser.getLastname() + ", " + updatedUser.getFirstname() + " " + updatedUser.getMiddlename() + ", " + updatedUser.getSuffix();
        }
        String details = loggedInUser.getRoleName()+" "+loggedInUser.getUsername()+" edited "+userRole+" "+username+"'s basic user information. ("+fullname+")";
        
        Roles selectedRole = rolesRepo.findById(editedUser.getRole().getId());
        updatedUser.setRole(selectedRole);
        
        updatedUser.setUsername(editedUser.getUsername());
        updatedUser.setLastname(editedUser.getLastname());
        updatedUser.setFirstname(editedUser.getFirstname());
        updatedUser.setMiddlename(editedUser.getMiddlename());
        updatedUser.setSuffix(editedUser.getSuffix());
        
        LogDate log_date = new LogDate();
        LogSummary log_summary = new LogSummary();
        UserLogs user_logs = new UserLogs();
        
//        repo.save(updatedUser);
//        return "redirect:/users";
        try{
            repo.save(updatedUser);
            saveEditCurrentUserLogs(
                    updatedUser, 
                    log_date, 
                    log_summary, 
                    user_logs, 
//                    fullname, 
//                    username, 
                    details, 
                    loggedInUser
            );
            return "redirect:/users?success";
        }catch(Exception e){
            redirectAttributes.addFlashAttribute("error", "An Error Occurred!");
            return "redirect:/users/edit/{id}?error";
        }
        
    }
    
    @GetMapping("/users/edit/password/{id}")
    public String editUserPasswordForm(@PathVariable("id") Integer id, Model model){
        
        User editUser = repo.findById(id);
        
        model.addAttribute("user", editUser);
        
        model.addAttribute("title", "Change Password");
        return "edituserpassword";
        
    }
    
    @PostMapping("/users/edit/password/{id}")
    public String editUserPassword(
            @AuthenticationPrincipal CustomUserDetails loggedInUser, 
            @PathVariable("id") Integer id,
            @ModelAttribute("user") User editedUser,
//            LogDate log_date, 
//            LogSummary log_summary, 
//            UserLogs user_logs,
            RedirectAttributes redirectAttributes){
        
        User currentEditedUser = repo.findById(id);
        
//        User updatedUser = repo.findById(editedUser.getId());
        String username = currentEditedUser.getUsername();
        String userRole = currentEditedUser.getRole().getName();
        String fullname = currentEditedUser.getLastname() + ", " + currentEditedUser.getFirstname() + " " + currentEditedUser.getMiddlename();
        if(currentEditedUser.getSuffix() != null){
            fullname = currentEditedUser.getLastname() + ", " + currentEditedUser.getFirstname() + " " + currentEditedUser.getMiddlename() + ", " + currentEditedUser.getSuffix();
        }
        String details = loggedInUser.getRoleName()+" "+loggedInUser.getUsername()+" changed "+userRole+" "+username+"'s password. ("+fullname+")";
        
        String hashEditedPass = passEncoder.encode(editedUser.getPassword());
        
        currentEditedUser.setPassword(hashEditedPass);
        
        LogDate log_date = new LogDate();
        LogSummary log_summary = new LogSummary();
        UserLogs user_logs = new UserLogs();
        
        try{
            repo.save(currentEditedUser);
            saveEditCurrentUserLogs(
                currentEditedUser, 
                log_date, 
                log_summary, 
                user_logs, 
//            String fullname, 
//            String username, 
                details, 
                loggedInUser
            );
            return "redirect:/users/view/{id}?passwordchangesuccess";
        }catch(Exception e){
            redirectAttributes.addFlashAttribute("error", "Invalid Password");
            return "redirect:/users/edit/password/{id}?error";
        }
        
    }
    
    @PostMapping("/users/remove/{id}")
    public String removeUser(
            @AuthenticationPrincipal CustomUserDetails loggedInUser, 
            @PathVariable("id") Long id, 
            @ModelAttribute("users") User selectedUser, 
            Model model,
            RedirectAttributes redirectAttributes){
        
        User removedUser = repo.findById(selectedUser.getId());
        String username = removedUser.getUsername();
        String userRole = removedUser.getRole().getName();
        String fullname = removedUser.getLastname() + ", " + removedUser.getFirstname() + " " + removedUser.getMiddlename();
        if(selectedUser.getSuffix() != null){
            fullname = removedUser.getLastname() + ", " + removedUser.getFirstname() + " " + removedUser.getMiddlename() + ", " + removedUser.getSuffix();
        }
        String details = loggedInUser.getRoleName()+" "+loggedInUser.getUsername()+" removed "+userRole+" "+username+"'s from the system. ("+fullname+")";
        
//        removedUser.setId(id);

        LogDate log_date = new LogDate();
        LogSummary log_summary = new LogSummary();
        UserLogs user_logs = new UserLogs();
        
        if(id == loggedInUser.getId()){
            return "redirect:/users?youcannotdeleteyourownaccount";
        }
        saveRemoveUserLogs(
            removedUser, 
            log_date, 
            log_summary, 
            user_logs, 
//            String fullname, 
//            String username, 
            details, 
            loggedInUser);
        repo.deleteById(id);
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
    
    private void saveAddUserLogs(User user, LogDate log_date, LogSummary log_summary, UserLogs user_logs, String fullname, String username, Authentication authentication){
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        
        LocalDateTime logDateTime = java.time.LocalDateTime.now();

        log_date.setLogDateTime(logDateTime);
        log_date.setLogActionId(1);
        log_date.setLogTypeId(1);
        
        logdateRepo.save(log_date);
        
        log_summary.setLogDateId(log_date.getId());
        log_summary.setLogActionId(1);
        log_summary.setLogTypeId(1);
<<<<<<< Updated upstream
        log_summary.setDetails(userDetails.getRoleName()+" "+userDetails.getUsername()+" added user "+username+" ("+fullname+")");
=======
        log_summary.setDetails("Added user "+username+" ("+fullname+")");
>>>>>>> Stashed changes
        log_summary.setChangedBy(userDetails.getId());
        
        logsummaryRepo.save(log_summary);
        
        user_logs.setUserId(user.getId());
        user_logs.setLogTypeId(1);
        user_logs.setLogActionId(1);
<<<<<<< Updated upstream
        user_logs.setLogDateId(log_date.getId());
        user_logs.setLogSummaryId(log_summary.getId());
        user_logs.setRoleId(user.getRole().getId());
        user_logs.setUsername(user.getUsername());
        user_logs.setPassword(user.getPassword());
        user_logs.setLastname(user.getLastname());
        user_logs.setFirstname(user.getFirstname());
        user_logs.setMiddlename(user.getMiddlename());
        user_logs.setSuffix(user.getSuffix());
        user_logs.setCreatedAt(user.getCreatedAt());
        
        userlogsRepo.save(user_logs);
        

        // LocalDateTime logDateTimeId = logdateRepo.findByDateTime(logDateTime).getId();

    }
    
    private void saveEditCurrentUserLogs(
            User user, 
            LogDate log_date, 
            LogSummary log_summary, 
            UserLogs user_logs, 
//            String fullname, 
//            String username, 
            String log_summaryDetails, 
            @AuthenticationPrincipal CustomUserDetails loggedInUser){
//        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        
        LocalDateTime logDateTime = java.time.LocalDateTime.now();

        log_date.setLogDateTime(logDateTime);
        log_date.setLogActionId(2);
        log_date.setLogTypeId(1);
        
        logdateRepo.save(log_date);
        
        log_summary.setLogDateId(log_date.getId());
        log_summary.setLogActionId(2);
        log_summary.setLogTypeId(1);
        log_summary.setDetails(log_summaryDetails);
        log_summary.setChangedBy(loggedInUser.getId());
        
        logsummaryRepo.save(log_summary);
        
        user_logs.setUserId(user.getId());
        user_logs.setLogTypeId(1);
        user_logs.setLogActionId(2);
        user_logs.setLogDateId(log_date.getId());
        user_logs.setLogSummaryId(log_summary.getId());
        user_logs.setRoleId(user.getRole().getId());
        user_logs.setUsername(user.getUsername());
        user_logs.setPassword(user.getPassword());
        user_logs.setLastname(user.getLastname());
        user_logs.setFirstname(user.getFirstname());
        user_logs.setMiddlename(user.getMiddlename());
        user_logs.setSuffix(user.getSuffix());
        user_logs.setCreatedAt(user.getCreatedAt());
        
        userlogsRepo.save(user_logs);
        

        // LocalDateTime logDateTimeId = logdateRepo.findByDateTime(logDateTime).getId();

    }
    
    private void saveRemoveUserLogs(
            User user, 
            LogDate log_date, 
            LogSummary log_summary, 
            UserLogs user_logs, 
//            String fullname, 
//            String username, 
            String log_summaryDetails, 
            @AuthenticationPrincipal CustomUserDetails loggedInUser){
//        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        
        LocalDateTime logDateTime = java.time.LocalDateTime.now();

        log_date.setLogDateTime(logDateTime);
        log_date.setLogActionId(3);
        log_date.setLogTypeId(1);
        
        logdateRepo.save(log_date);
        
        log_summary.setLogDateId(log_date.getId());
        log_summary.setLogActionId(3);
        log_summary.setLogTypeId(1);
        log_summary.setDetails(log_summaryDetails);
        log_summary.setChangedBy(loggedInUser.getId());
        
        logsummaryRepo.save(log_summary);
        
        user_logs.setUserId(user.getId());
        user_logs.setLogTypeId(1);
        user_logs.setLogActionId(3);
        user_logs.setLogDateId(log_date.getId());
        user_logs.setLogSummaryId(log_summary.getId());
        user_logs.setRoleId(user.getRole().getId());
        user_logs.setUsername(user.getUsername());
        user_logs.setPassword(user.getPassword());
        user_logs.setLastname(user.getLastname());
        user_logs.setFirstname(user.getFirstname());
        user_logs.setMiddlename(user.getMiddlename());
        user_logs.setSuffix(user.getSuffix());
        user_logs.setCreatedAt(user.getCreatedAt());
        
        userlogsRepo.save(user_logs);
=======
        user_logs.setLogSummaryId(log_summary.getId());
        
>>>>>>> Stashed changes
        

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
