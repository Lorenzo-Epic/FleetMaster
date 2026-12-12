package com.nhlstenden.fleetmaster.table;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "\"TransportOrder\"", schema = "fleetmaster")
public class TransportOrder
{
    @Id
    @Size(max = 10)
    @Column(name = "order_id", nullable = false, length = 10)
    private String orderId;
    @Column(name = "load_type", length = Integer.MAX_VALUE)
    private String loadType;
    @Column(name = "load_weight_kg", precision = 12, scale = 3)
    private BigDecimal loadWeightKg;
    @Column(name = "planned_pickup_at")
    private OffsetDateTime plannedPickupAt;
    @Column(name = "planned_delivery_at")
    private OffsetDateTime plannedDeliveryAt;
    @Column(name = "status", length = Integer.MAX_VALUE)
    private String status;
    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "vehicle_id", nullable = false)
    private Vehicle vehicle;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "driver_user_id")
    private UserAccount driver;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pickup_location_id")
    private Location pickupLocation;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "delivery_location_id")
    private Location deliveryLocation;
    
    public String getOrderId()
    {
        return this.orderId;
    }
    
    public void setOrderId(String orderId)
    {
        this.orderId = orderId;
    }
    
    public String getLoadType()
    {
        return this.loadType;
    }
    
    public void setLoadType(String loadType)
    {
        this.loadType = loadType;
    }
    
    public BigDecimal getLoadWeightKg()
    {
        return this.loadWeightKg;
    }
    
    public void setLoadWeightKg(BigDecimal loadWeightKg)
    {
        this.loadWeightKg = loadWeightKg;
    }
    
    public OffsetDateTime getPlannedPickupAt()
    {
        return this.plannedPickupAt;
    }
    
    public void setPlannedPickupAt(OffsetDateTime plannedPickupAt)
    {
        this.plannedPickupAt = plannedPickupAt;
    }
    
    public OffsetDateTime getPlannedDeliveryAt()
    {
        return this.plannedDeliveryAt;
    }
    
    public void setPlannedDeliveryAt(OffsetDateTime plannedDeliveryAt)
    {
        this.plannedDeliveryAt = plannedDeliveryAt;
    }
    
    public String getStatus()
    {
        return this.status;
    }
    
    public void setStatus(String status)
    {
        this.status = status;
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
