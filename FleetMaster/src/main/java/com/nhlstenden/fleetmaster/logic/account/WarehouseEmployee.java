package com.nhlstenden.fleetmaster.logic.account;

import com.nhlstenden.fleetmaster.Company;
import com.nhlstenden.fleetmaster.UserAccount;
import jakarta.persistence.Entity;

import java.time.OffsetDateTime;

@Entity
public class WarehouseEmployee extends UserAccount
{
    protected WarehouseEmployee()
    {
        super();
    }
    
    public WarehouseEmployee(Integer failedLoginAttempts, String userId, String email, String passwordHash, String name, String role, OffsetDateTime blockedUntil, OffsetDateTime emailVerifiedAt, Company company)
    {
        super(failedLoginAttempts, userId, email, passwordHash, name, role, blockedUntil, emailVerifiedAt, company);
    }
}
