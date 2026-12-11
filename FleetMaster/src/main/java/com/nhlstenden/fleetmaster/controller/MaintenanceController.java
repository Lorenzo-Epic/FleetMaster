package com.nhlstenden.fleetmaster.controller;

import com.nhlstenden.fleetmaster.service.MaintenanceService;
import com.nhlstenden.fleetmaster.table.Maintenance;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class MaintenanceController
{
    private final MaintenanceService service;
    
    public MaintenanceController(MaintenanceService service)
    {
        this.service = service;
    }
    
    @GetMapping(value = "/maintenance", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Maintenance> getMaintenance()
    {
        return this.service.findAll();
    }
    
    @GetMapping(value = "/maintenance", params = "registrationNumber", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Maintenance> getMaintenanceByVehicleRegistrationNumber(@RequestParam String registrationNumber)
    {
        return this.service.findByVehicleRegistrationNumber(registrationNumber);
    }
}
