/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.gov_peo.controller;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import java.security.SecureRandom;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.example.gov_peo.config.CustomUserDetails;

import com.example.gov_peo.model.User;
import com.example.gov_peo.repository.UserRepository;

import com.example.gov_peo.model.Projects;
import com.example.gov_peo.repository.ProjectsRepository;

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

/**
 *
 * @author pgoqm
 */
@Controller
public class ProjectController {
    
    @Autowired
    private UserRepository userRepo;
    
    @Autowired
    private ProjectsRepository projectRepo;
    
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
    
    @GetMapping("/projects/add")
    public String addProjectForm(@AuthenticationPrincipal CustomUserDetails loggedInUser, Model model){
        
        model.addAttribute("project", new Projects());
        return "addproject";
        
    }
    
    @PostMapping("/projects/add")
    public String addProject(
            @AuthenticationPrincipal CustomUserDetails loggedInUser,
            @ModelAttribute("project") Projects project,
            Model model){
        
//        Contractors contractor_id = new Contractors();
//        contractor_id.setId(null);
//        project.setContractor_id(contractor_id);
        
//        User created_by = new User();
//        created_by.setId(loggedInUser.getId());
//        project.setCreatedBy(created_by);
//        proje
        
        projectRepo.save(project);
        return "redirect:/projects";
        
    }
    
    @GetMapping("/projects/{id}")
    public String viewProjects(
            @AuthenticationPrincipal CustomUserDetails loggedInUser,
            @PathVariable("id") Integer id,
            Model model){
        
        Projects project = projectRepo.findById(id);
        User created_by = userRepo.findById(project.getCreatedBy());
        Contractors contractors = contractorRepo.findById(project.getContractorId());
        
        if(project == null){
            return "redirect:/projects?projectnotfound";
        }
        
        model.addAttribute("contractor", contractors);
        model.addAttribute("createdByRole", created_by.getRole().getName());
        model.addAttribute("createdBy", created_by);
        model.addAttribute("viewProject", project);
        return "viewproject";
        
    }
    
}
