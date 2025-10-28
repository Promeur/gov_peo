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
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.annotation.AuthenticationPrincipal;

import java.time.LocalDateTime;

import com.example.gov_peo.config.CustomUserDetails;

import com.example.gov_peo.service.LogsService;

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

/**
 *
 * @author pgoqm
 */
@Controller
public class ContractorController {
    
    @Autowired
    private ContractorsRepository contractorRepo;
    
    @Autowired
    private LogsService logsService;
    
    @GetMapping("/contractors/add")
    public String showAddContractorsForm(@AuthenticationPrincipal CustomUserDetails loggedInUser, Model model){
        
        model.addAttribute("contractor", new Contractors());
        return "addcontractor";
        
    }
    
    @PostMapping("/contractors/add")
    public String addContractors(
            @AuthenticationPrincipal CustomUserDetails loggedInUser, 
            @ModelAttribute("contractor") Contractors contractor,
            LogDate log_date,
            LogSummary log_summary,
            Model model){
        
        String contractorName = contractor.getContractorName();
        String details = loggedInUser.getRoleName() + " " + loggedInUser.getUsername() + " added Contractor " + contractorName + ".";
        
        contractor.setCreatedAt(java.time.LocalDateTime.now());
        
        contractorRepo.save(contractor);
        
        logsService.saveContractorLogs(loggedInUser,contractor,details);
        return "redirect:/contractors";
        
    }
    
}
