package com.nhlstenden.fleetmaster.service;

import com.nhlstenden.fleetmaster.repository.MaintenanceRepository;
import com.nhlstenden.fleetmaster.table.Maintenance;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MaintenanceService
{
    private final MaintenanceRepository repository;
    
    public MaintenanceService(MaintenanceRepository repository)
    {
        this.repository = repository;
    }
    
    public List<Maintenance> findAll()
    {
        return (List<Maintenance>) this.repository.findAll();
    }
    
    public List<Maintenance> findByVehicleRegistrationNumber(String registrationNumber)
    {
        List<Maintenance> allMaintenance = this.findAll();
        List<Maintenance> result = new ArrayList<>();
        
        for (Maintenance entry : allMaintenance)
        {
            if (entry.getVehicle().getRegistrationNumber().equals(registrationNumber))
            {
                result.add(entry);
            }
        }
        return result;
    }
}
