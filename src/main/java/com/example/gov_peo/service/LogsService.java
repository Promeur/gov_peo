/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.gov_peo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
// import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.anno

import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import java.security.SecureRandom;

import java.time.LocalDateTime;

import com.example.gov_peo.config.CustomUserDetails;

import com.example.gov_peo.model.User;
import com.example.gov_peo.repository.UserRepository;

import com.example.gov_peo.model.Contractors;
import com.example.gov_peo.repository.ContractorsRepository;

import com.example.gov_peo.model.Projects;
import com.example.gov_peo.repository.ProjectsRepository;

import com.example.gov_peo.model.Roles;
import com.example.gov_peo.repository.RolesRepository;

import com.example.gov_peo.model.LogDate;
import com.example.gov_peo.repository.LogDateRepository;

import com.example.gov_peo.model.LogSummary;
import com.example.gov_peo.repository.LogSummaryRepository;

import com.example.gov_peo.model.UserLogs;
import com.example.gov_peo.repository.UserLogsRepository;

import com.example.gov_peo.model.ContractorsLogs;
import com.example.gov_peo.repository.ContractorsLogsRepository;


/**
 *
 * @author pgoqm
 */
@Service
public class LogsService {
    
    @Autowired
    private UserRepository userRepo;
    
    @Autowired
    private ProjectsRepository projRepo;
    
    @Autowired
    private ContractorsRepository contRepo;
    
    @Autowired
    private LogDateRepository log_dateRepo;
    
    @Autowired
    private LogSummaryRepository log_summaryRepo;
    
    @Autowired
    private ContractorsLogsRepository contractors_logsRepo;
    
//    @Autowired
//    private 
    
    public void saveProjectLogs(
            @AuthenticationPrincipal CustomUserDetails loggedInUser,
            Projects project,
            Integer log_action,
            Integer log_type,
            String details){
        
        LogDate log_date = new LogDate();
        LogSummary log_summary = new LogSummary();
        ContractorsLogs contractors_logs = new ContractorsLogs();
        
        LocalDateTime logDateTime = java.time.LocalDateTime.now();
        
        log_date.setLogDateTime(logDateTime);
        log_date.setLogActionId(log_action);
        log_date.setLogTypeId(log_type);
        
        log_dateRepo.save(log_date);
        
        log_summary.setLogDateId(log_date.getId());
        log_summary.setLogActionId(log_action);
        log_summary.setLogTypeId(log_type);
        log_summary.setDetails(details);
        log_summary.setChangedBy(loggedInUser.getId());
        
        log_summaryRepo.save(log_summary);
        
    }
    
    public void saveContractorLogs(
            @AuthenticationPrincipal CustomUserDetails loggedInUser, 
            Contractors contractor,
            String details){
        
        LogDate log_date = new LogDate();
        LogSummary log_summary = new LogSummary();
        ContractorsLogs contractors_logs = new ContractorsLogs();
        
        LocalDateTime logDateTime = java.time.LocalDateTime.now();

        log_date.setLogDateTime(logDateTime);
        log_date.setLogActionId(1);
        log_date.setLogTypeId(3);
        
        log_dateRepo.save(log_date);
        
        log_summary.setLogDateId(log_date.getId());
        log_summary.setLogActionId(1);
        log_summary.setLogTypeId(3);
        log_summary.setDetails(details);
        log_summary.setChangedBy(loggedInUser.getId());
        
        log_summaryRepo.save(log_summary);
        
        contractors_logs.setContractorId(contractor.getId());
        contractors_logs.setLogTypeId(3);
        contractors_logs.setLogActionId(1);
        contractors_logs.setLogDateId(log_date.getId());
        contractors_logs.setLogSummaryId(log_summary.getId());
        contractors_logs.setContractorName(contractor.getContractorName());
        contractors_logs.setContactPerson(contractor.getContactPerson());
        contractors_logs.setContactNumber(contractor.getContactNumber());
        contractors_logs.setEmail(contractor.getEmail());
        contractors_logs.setAddress(contractor.getAddress());
        contractors_logs.setCreatedAt(contractor.getCreatedAt());
        
        contractors_logsRepo.save(contractors_logs);
        
    }
    
}
