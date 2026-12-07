package com.nhlstenden.fleetmaster.controller;

import com.nhlstenden.fleetmaster.service.VehicleService;
import com.nhlstenden.fleetmaster.table.Vehicle;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class VehicleController
{
    private final VehicleService vehicleService;
    
    public VehicleController(VehicleService vehicleService)
    {
        this.vehicleService = vehicleService;
    }
    
    @GetMapping("/vehicles")
    public List<Vehicle> getVehicles()
    {
        return this.vehicleService.findAll();
    }
}
