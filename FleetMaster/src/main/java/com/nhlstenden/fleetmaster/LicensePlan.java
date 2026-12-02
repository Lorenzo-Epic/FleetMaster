package com.nhlstenden.fleetmaster;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "\"LicensePlan\"", schema = "fleetmaster")
public class LicensePlan
{
    @Id
    @Size(max = 10)
    @Column(name = "plan_id", nullable = false, length = 10)
    private String planId;
    @Column(name = "name", length = Integer.MAX_VALUE)
    private String name;
    @Column(name = "monthly_price", precision = 12, scale = 2)
    private BigDecimal monthlyPrice;
    @Column(name = "max_drivers")
    private Integer maxDrivers;
    @Column(name = "max_active_orders")
    private Integer maxActiveOrders;
    @OneToMany(mappedBy = "plan")
    private Set<Subscription> subscriptions = new LinkedHashSet<>();
    
    public String getPlanId()
    {
        return this.planId;
    }
    
    public void setPlanId(String planId)
    {
        this.planId = planId;
    }
    
    public String getName()
    {
        return this.name;
    }
    
    public void setName(String name)
    {
        this.name = name;
    }
    
    public BigDecimal getMonthlyPrice()
    {
        return this.monthlyPrice;
    }
    
    public void setMonthlyPrice(BigDecimal monthlyPrice)
    {
        this.monthlyPrice = monthlyPrice;
    }
    
    public Integer getMaxDrivers()
    {
        return this.maxDrivers;
    }
    
    public void setMaxDrivers(Integer maxDrivers)
    {
        this.maxDrivers = maxDrivers;
    }
    
    public Integer getMaxActiveOrders()
    {
        return this.maxActiveOrders;
    }
    
    public void setMaxActiveOrders(Integer maxActiveOrders)
    {
        this.maxActiveOrders = maxActiveOrders;
    }
    
    public Set<Subscription> getSubscriptions()
    {
        return this.subscriptions;
    }
    
    public void setSubscriptions(Set<Subscription> subscriptions)
    {
        this.subscriptions = subscriptions;
    }
}
