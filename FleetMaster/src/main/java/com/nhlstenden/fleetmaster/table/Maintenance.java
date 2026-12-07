package com.nhlstenden.fleetmaster.table;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

@Entity
@Table(name = "\"Maintenance\"", schema = "fleetmaster")
public class Maintenance
{
    @Id
    @Size(max = 10)
    @Column(name = "maintenance_id", nullable = false, length = 10)
    private String maintenanceId;
    @Column(name = "maintenance_date")
    private LocalDate maintenanceDate;
    @Column(name = "maintenance_type", length = Integer.MAX_VALUE)
    private String maintenanceType;
    @Column(name = "result", length = Integer.MAX_VALUE)
    private String result;
    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "vehicle_id", nullable = false)
    private Vehicle vehicle;
    
    public String getMaintenanceId()
    {
        return this.maintenanceId;
    }
    
    public void setMaintenanceId(String maintenanceId)
    {
        this.maintenanceId = maintenanceId;
    }
    
    public LocalDate getMaintenanceDate()
    {
        return this.maintenanceDate;
    }
    
    public void setMaintenanceDate(LocalDate maintenanceDate)
    {
        this.maintenanceDate = maintenanceDate;
    }
    
    public String getMaintenanceType()
    {
        return this.maintenanceType;
    }
    
    public void setMaintenanceType(String maintenanceType)
    {
        this.maintenanceType = maintenanceType;
    }
    
    public String getResult()
    {
        return this.result;
    }
    
    public void setResult(String result)
    {
        this.result = result;
    }
    
    public Vehicle getVehicle()
    {
        return this.vehicle;
    }
    
    public void setVehicle(Vehicle vehicle)
    {
        this.vehicle = vehicle;
    }
}
