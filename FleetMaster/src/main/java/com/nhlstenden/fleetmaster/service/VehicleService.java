package com.nhlstenden.fleetmaster.service;

import com.nhlstenden.fleetmaster.repository.VehicleRepository;
import com.nhlstenden.fleetmaster.table.Vehicle;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleService
{
    private final VehicleRepository repository;
    
    public VehicleService(VehicleRepository repository)
    {
        this.repository = repository;
    }
    
    public List<Vehicle> findAll()
    {
        return (List<Vehicle>) this.repository.findAll();
    }
}
