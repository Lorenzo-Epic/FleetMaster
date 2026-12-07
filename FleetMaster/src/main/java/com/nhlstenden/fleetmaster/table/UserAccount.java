package com.nhlstenden.fleetmaster.table;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.OffsetDateTime;

@Entity
@Table(name = "\"UserAccount\"", schema = "fleetmaster")
public class UserAccount
{
    @Id
    @Size(max = 10)
    @Column(name = "user_id", nullable = false, length = 10)
    private String userId;
    @Column(name = "email", length = Integer.MAX_VALUE)
    private String email;
    @Column(name = "password_hash", length = Integer.MAX_VALUE)
    private String passwordHash;
    @Column(name = "name", length = Integer.MAX_VALUE)
    private String name;
    @Column(name = "role", length = Integer.MAX_VALUE)
    private String role;
    @Column(name = "failed_login_attempts")
    private Integer failedLoginAttempts;
    @Column(name = "blocked_until")
    private OffsetDateTime blockedUntil;
    @Column(name = "email_verified_at")
    private OffsetDateTime emailVerifiedAt;
    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;
    
    protected UserAccount()
    {
    }
    
    public UserAccount(Integer failedLoginAttempts, String userId, String email, String passwordHash, String name, String role, OffsetDateTime blockedUntil, OffsetDateTime emailVerifiedAt, Company company)
    {
        this.failedLoginAttempts = failedLoginAttempts;
        this.userId = userId;
        this.email = email;
        this.passwordHash = passwordHash;
        this.name = name;
        this.role = role;
        this.blockedUntil = blockedUntil;
        this.emailVerifiedAt = emailVerifiedAt;
        this.company = company;
    }
    
    public String getUserId()
    {
        return this.userId;
    }
    
    public void setUserId(String userId)
    {
        this.userId = userId;
    }
    
    public String getEmail()
    {
        return this.email;
    }
    
    public void setEmail(String email)
    {
        this.email = email;
    }
    
    public String getPasswordHash()
    {
        return this.passwordHash;
    }
    
    public void setPasswordHash(String passwordHash)
    {
        this.passwordHash = passwordHash;
    }
    
    public String getName()
    {
        return this.name;
    }
    
    public void setName(String name)
    {
        this.name = name;
    }
    
    public String getRole()
    {
        return this.role;
    }
    
    public void setRole(String role)
    {
        this.role = role;
    }
    
    public Integer getFailedLoginAttempts()
    {
        return this.failedLoginAttempts;
    }
    
    public void setFailedLoginAttempts(Integer failedLoginAttempts)
    {
        this.failedLoginAttempts = failedLoginAttempts;
    }
    
    public OffsetDateTime getBlockedUntil()
    {
        return this.blockedUntil;
    }
    
    public void setBlockedUntil(OffsetDateTime blockedUntil)
    {
        this.blockedUntil = blockedUntil;
    }
    
    public OffsetDateTime getEmailVerifiedAt()
    {
        return this.emailVerifiedAt;
    }
    
    public void setEmailVerifiedAt(OffsetDateTime emailVerifiedAt)
    {
        this.emailVerifiedAt = emailVerifiedAt;
    }
    
    public Company getCompany()
    {
        return this.company;
    }
    
    public void setCompany(Company company)
    {
        this.company = company;
    }
}
