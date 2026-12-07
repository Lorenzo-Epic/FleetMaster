package com.nhlstenden.fleetmaster.controller;

import com.nhlstenden.fleetmaster.table.UserAccount;
import com.nhlstenden.fleetmaster.table.Vehicle;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController
{
    private UserAccount userAccount;
    private Vehicle vehicle;
    
    @GetMapping("/accounts")
    public String getEmail()
    {
        return this.userAccount.getEmail();
    }
    
    @PostMapping("/accounts")
    public void addAccount(@RequestBody String email)
    {
        this.userAccount.setEmail(email);
    }
    
    @GetMapping("/welcome")
    public String welcome()
    {
        return "Welcome to FleetMaster Spring Boot REST API!";
    }
}
