package com.nhlstenden.fleetmaster.table;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "\"Vehicle\"", schema = "fleetmaster")
public class Vehicle
{
    @Id
    @Size(max = 10)
    @Column(name = "vehicle_id", nullable = false, length = 10)
    private String vehicleId;
    @Column(name = "registration_number", length = Integer.MAX_VALUE)
    private String registrationNumber;
    @Column(name = "vehicle_type", length = Integer.MAX_VALUE)
    private String vehicleType;
    @Column(name = "load_capacity_kg", precision = 12, scale = 3)
    private BigDecimal loadCapacityKg;
    @Column(name = "supported_load_type", length = Integer.MAX_VALUE)
    private String supportedLoadType;
    @Column(name = "manufacture_year")
    private Integer manufactureYear;
    @Column(name = "operational_status", length = Integer.MAX_VALUE)
    private String operationalStatus;
    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;
    //    not in the SQL table for Vehicle but this makes it easier to see the maintainance records
//      attached to vehicle.
    @OneToMany(mappedBy = "vehicle")
    private List<Maintenance> maintenanceRecords = new ArrayList<>();
    
    public String getVehicleId()
    {
        return this.vehicleId;
    }
    
    public void setVehicleId(String vehicleId)
    {
        this.vehicleId = vehicleId;
    }
    
    public String getRegistrationNumber()
    {
        return this.registrationNumber;
    }
    
    public void setRegistrationNumber(String registrationNumber)
    {
        this.registrationNumber = registrationNumber;
    }
    
    public List<Maintenance> getMaintenanceRecords()
    {
        return this.maintenanceRecords;
    }
    
    public void setMaintenanceRecords(List<Maintenance> maintenanceRecords)
    {
        this.maintenanceRecords = new ArrayList<>(maintenanceRecords);
    }
    
    public String getVehicleType()
    {
        return this.vehicleType;
    }
    
    public void setVehicleType(String vehicleType)
    {
        this.vehicleType = vehicleType;
    }
    
    public BigDecimal getLoadCapacityKg()
    {
        return this.loadCapacityKg;
    }
    
    public void setLoadCapacityKg(BigDecimal loadCapacityKg)
    {
        this.loadCapacityKg = loadCapacityKg;
    }
    
    public String getSupportedLoadType()
    {
        return this.supportedLoadType;
    }
    
    public void setSupportedLoadType(String supportedLoadType)
    {
        this.supportedLoadType = supportedLoadType;
    }
    
    public Integer getManufactureYear()
    {
        return this.manufactureYear;
    }
    
    public void setManufactureYear(Integer manufactureYear)
    {
        this.manufactureYear = manufactureYear;
    }
    
    public String getOperationalStatus()
    {
        return this.operationalStatus;
    }
    
    public void setOperationalStatus(String operationalStatus)
    {
        this.operationalStatus = operationalStatus;
    }
    
    public Company getCompany()
    {
        return this.company;
    }
    
    public void setCompany(Company company)
    {
        this.company = company;
    }
    
    public void addMaintenanceRecord(Maintenance maintenanceRecord)
    {
        this.maintenanceRecords.add(maintenanceRecord);
    }
}
