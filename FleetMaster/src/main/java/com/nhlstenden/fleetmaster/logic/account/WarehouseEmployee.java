package com.nhlstenden.fleetmaster.logic.account;

import jakarta.persistence.Entity;

@Entity
public class WarehouseEmployee extends Account
{
    protected WarehouseEmployee()
    {
        super();
    }
    
    public WarehouseEmployee(String emailAddress, String passwordHash, String name, String filterPreferences, String role)
    {
        super(emailAddress, passwordHash, name, filterPreferences, role);
    }
}
