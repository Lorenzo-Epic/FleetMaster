package com.nhlstenden.fleetmaster.controller;

import com.nhlstenden.fleetmaster.service.VehicleService;
import com.nhlstenden.fleetmaster.table.Vehicle;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class VehicleController
{
    private final VehicleService service;
    
    public VehicleController(VehicleService service)
    {
        this.service = service;
    }
    
    @GetMapping(value = "/vehicles", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Vehicle> getVehicles()
    {
        return this.service.findAll();
    }
}
