package com.nhlstenden.fleetmaster.table;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;

import java.time.OffsetDateTime;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "\"Company\"", schema = "fleetmaster")
public class Company
{
    @Id
    @Size(max = 10)
    @Column(name = "company_id", nullable = false, length = 10)
    private String companyId;
    @Column(name = "company_name", length = Integer.MAX_VALUE)
    private String companyName;
    @Column(name = "business_email", length = Integer.MAX_VALUE)
    private String businessEmail;
    @Column(name = "activated_at")
    private OffsetDateTime activatedAt;
    @Column(name = "account_status", length = Integer.MAX_VALUE)
    private String accountStatus;
    @OneToMany(mappedBy = "company")
    private Set<UserAccount> userAccounts = new LinkedHashSet<>();
    @OneToMany
    @JoinColumn(name = "company_id")
    private Set<DiscountAward> discountAwards = new LinkedHashSet<>();
    @OneToMany
    @JoinColumn(name = "company_id")
    private Set<Location> locations = new LinkedHashSet<>();
    @OneToMany
    @JoinColumn(name = "company_id")
    private Set<Subscription> subscriptions = new LinkedHashSet<>();
    @OneToMany
    @JoinColumn(name = "company_id")
    private Set<TransportOrder> transportOrders = new LinkedHashSet<>();
    @OneToMany
    @JoinColumn(name = "company_id")
    private Set<Vehicle> vehicles = new LinkedHashSet<>();
    
    protected Company()
    {
    }
    
    public Company(String companyId, String companyName, String businessEmail, OffsetDateTime activatedAt, String accountStatus, Set<UserAccount> userAccounts)
    {
        this.companyId = companyId;
        this.companyName = companyName;
        this.businessEmail = businessEmail;
        this.activatedAt = activatedAt;
        this.accountStatus = accountStatus;
        this.userAccounts = userAccounts;
    }
    
    public String getCompanyId()
    {
        return this.companyId;
    }
    
    public void setCompanyId(String companyId)
    {
        this.companyId = companyId;
    }
    
    public String getCompanyName()
    {
        return this.companyName;
    }
    
    public void setCompanyName(String companyName)
    {
        this.companyName = companyName;
    }
    
    public String getBusinessEmail()
    {
        return this.businessEmail;
    }
    
    public void setBusinessEmail(String businessEmail)
    {
        this.businessEmail = businessEmail;
    }
    
    public OffsetDateTime getActivatedAt()
    {
        return this.activatedAt;
    }
    
    public void setActivatedAt(OffsetDateTime activatedAt)
    {
        this.activatedAt = activatedAt;
    }
    
    public String getAccountStatus()
    {
        return this.accountStatus;
    }
    
    public void setAccountStatus(String accountStatus)
    {
        this.accountStatus = accountStatus;
    }
    
    public Set<UserAccount> getUserAccounts()
    {
        return this.userAccounts;
    }
    
    public void setUserAccounts(Set<UserAccount> userAccounts)
    {
        this.userAccounts = userAccounts;
    }
    
    public Set<DiscountAward> getDiscountAwards()
    {
        return this.discountAwards;
    }
    
    public void setDiscountAwards(Set<DiscountAward> discountAwards)
    {
        this.discountAwards = discountAwards;
    }
    
    public Set<Location> getLocations()
    {
        return this.locations;
    }
    
    public void setLocations(Set<Location> locations)
    {
        this.locations = locations;
    }
    
    public Set<Subscription> getSubscriptions()
    {
        return this.subscriptions;
    }
    
    public void setSubscriptions(Set<Subscription> subscriptions)
    {
        this.subscriptions = subscriptions;
    }
    
    public Set<TransportOrder> getTransportOrders()
    {
        return this.transportOrders;
    }
    
    public void setTransportOrders(Set<TransportOrder> transportOrders)
    {
        this.transportOrders = transportOrders;
    }
    
    public Set<Vehicle> getVehicles()
    {
        return this.vehicles;
    }
    
    public void setVehicles(Set<Vehicle> vehicles)
    {
        this.vehicles = vehicles;
    }
}
