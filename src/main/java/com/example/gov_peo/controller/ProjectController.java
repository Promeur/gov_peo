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

import java.time.LocalDateTime;

import java.util.List;

import com.example.gov_peo.config.CustomUserDetails;

import com.example.gov_peo.service.LogsService;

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
    
    @Autowired
    private LogsService logsService;
    
    @GetMapping("/projects/{id}")
    public String viewProjects(
            @AuthenticationPrincipal CustomUserDetails loggedInUser,
            @PathVariable("id") Integer id,
            Model model){
        
        User currentUser = userRepo.findById(loggedInUser.getId());
        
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
        
        model.addAttribute("username", currentUser.getUsername());
        model.addAttribute("lastname", currentUser.getLastname());
        model.addAttribute("firstname", currentUser.getFirstname());
        model.addAttribute("suffix", currentUser.getSuffix());
        model.addAttribute("role_id", currentUser.getRole().getId());
        return "viewproject";
        
    }
    
    @GetMapping("/projects/add")
    public String addProjectForm(@AuthenticationPrincipal CustomUserDetails loggedInUser, Model model){
        
        User currentUser = userRepo.findById(loggedInUser.getId());
        Projects project = new Projects();
        List<Contractors> contractor = contractorRepo.findAll();
        
        model.addAttribute("contractor", contractor);
        model.addAttribute("projects", project);
        
        model.addAttribute("username", currentUser.getUsername());
        model.addAttribute("lastname", currentUser.getLastname());
        model.addAttribute("firstname", currentUser.getFirstname());
        model.addAttribute("suffix", currentUser.getSuffix());
        model.addAttribute("role_id", currentUser.getRole().getId());
        
        
        return "addproject";
        
    }
    
    @PostMapping("/projects/add")
    public String addProject(
            @AuthenticationPrincipal CustomUserDetails loggedInUser,
            @ModelAttribute("projects") Projects project,
            Model model){
        
        Contractors assContractor = contractorRepo.findById(project.getId());
        String details = loggedInUser.getRoleName() + " " + loggedInUser.getUsername() + " added Project " + project.getProjectName() + ".";
        
        project.setCreatedBy(loggedInUser.getId());
        project.setCreatedAt(java.time.LocalDateTime.now());
        
        projectRepo.save(project);
        logsService.saveProjectLogs(loggedInUser,project,1,2,details);
        
        return "redirect:/projects";
        
    }
    
    @GetMapping("/projects/{id}/edit")
    public String editProjectForm(
            @AuthenticationPrincipal CustomUserDetails loggedInUser,
            @PathVariable("id") Integer id,
            Model model){
        
        User currentUser = userRepo.findById(loggedInUser.getId());
        Projects project = projectRepo.findById(id);
        List<Contractors> contractor = contractorRepo.findAll();
        
        if(project == null){
            return "redirect:/projects?notfound";
        }
        
        model.addAttribute("contractor", contractor);
        model.addAttribute("project", project);
        
        model.addAttribute("username", currentUser.getUsername());
        model.addAttribute("lastname", currentUser.getLastname());
        model.addAttribute("firstname", currentUser.getFirstname());
        model.addAttribute("suffix", currentUser.getSuffix());
        model.addAttribute("role_id", currentUser.getRole().getId());
        return "editproject";
        
    }
    
    @PostMapping("/projects/{id}/edit")
    public String editProject(
            @AuthenticationPrincipal CustomUserDetails loggedInUser,
            @PathVariable("id") Integer id,
            @ModelAttribute("project") Projects project,
            Model model){
        
        Projects updatedProject = projectRepo.findById(id); 
        updatedProject.setProjectName(project.getProjectName());
        updatedProject.setDescription(project.getDescription());
        updatedProject.setLocation(project.getLocation());
        updatedProject.setStatus(project.getStatus());
        updatedProject.setContractorId(project.getContractorId());
        updatedProject.setStartDate(project.getStartDate());
        updatedProject.setEndDate(project.getEndDate());
//        updatedProject.setContractorId(project.getContractorId());
        
        projectRepo.save(updatedProject);
        return "redirect:/projects/{id}";
        
    }
    
    @GetMapping("/projects/{id}/add/contractor")
    public String addContractorForm(
            @AuthenticationPrincipal CustomUserDetails loggedInUser,
            @PathVariable("id") Integer id,
            Model model){
        
        Projects project = projectRepo.findById(id);
        List<Contractors> contractor = contractorRepo.findAll();
        
        if(project == null){
            return "redirect:/projects?notfound";
        }
        
        model.addAttribute("contractor", contractor);
        model.addAttribute("project", project);
        return "assigncontractor";
        
    }
    
    @PostMapping("/projects/{id}/add/contractor")
    public String addContractor(
            @AuthenticationPrincipal CustomUserDetails loggedInUser,
            @PathVariable("id") Integer id,
            @ModelAttribute("project") Projects project,
            Model model){
        
        Projects updatedProject = projectRepo.findById(id);
//        updatedProject.setProjectName(project.getProjectName());
//        updatedProject.setDescription(project.getDescription());
        updatedProject.setContractorId(project.getContractorId());
        
        projectRepo.save(updatedProject);
        return "redirect:/projects/{id}";
        
    }
    
    @GetMapping("/projects/{id}/edit/status")
    public String editStatusForm(
            @AuthenticationPrincipal CustomUserDetails loggedInUser,
            @PathVariable("id") Integer id,
            Model model){
        
        Projects project = projectRepo.findById(id);
        
        
        if(project == null){
            return "redirect:/projects?notfound";
        }
        
        
        model.addAttribute("project", project);
        return "editprojstatus";
        
    }
    
    @PostMapping("/projects/{id}/edit/status")
    public String editStatus(
            @AuthenticationPrincipal CustomUserDetails loggedInUser,
            @PathVariable("id") Integer id,
            @ModelAttribute("project") Projects project,
            Model model){
        
        Projects updatedProject = projectRepo.findById(id);
        updatedProject.setStatus(project.getStatus());
        
        projectRepo.save(updatedProject);
        return "redirect:/projects/{id}";
        
    }
    
}
