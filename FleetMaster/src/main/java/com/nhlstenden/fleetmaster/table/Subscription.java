package com.nhlstenden.fleetmaster.table;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "\"Subscription\"", schema = "fleetmaster")
public class Subscription
{
    @Id
    @Size(max = 10)
    @Column(name = "subscription_id", nullable = false, length = 10)
    private String subscriptionId;
    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;
    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "plan_id", nullable = false)
    private LicensePlan plan;
    @OneToMany
    @JoinColumn(name = "subscription_id")
    private Set<Invoice> invoices = new LinkedHashSet<>();
    
    public String getSubscriptionId()
    {
        return this.subscriptionId;
    }
    
    public void setSubscriptionId(String subscriptionId)
    {
        this.subscriptionId = subscriptionId;
    }
    
    public Company getCompany()
    {
        return this.company;
    }
    
    public void setCompany(Company company)
    {
        this.company = company;
    }
    
    public LicensePlan getPlan()
    {
        return this.plan;
    }
    
    public void setPlan(LicensePlan plan)
    {
        this.plan = plan;
    }
    
    public Set<Invoice> getInvoices()
    {
        return this.invoices;
    }
    
    public void setInvoices(Set<Invoice> invoices)
    {
        this.invoices = invoices;
    }
}
