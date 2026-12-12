package com.nhlstenden.fleetmaster.table;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "\"Location\"", schema = "fleetmaster")
public class Location
{
    @Id
    @Size(max = 10)
    @Column(name = "location_id", nullable = false, length = 10)
    private String locationId;
    @Column(name = "name", length = Integer.MAX_VALUE)
    private String name;
    @Column(name = "address", length = Integer.MAX_VALUE)
    private String address;
    @Column(name = "location_type", length = Integer.MAX_VALUE)
    private String locationType;
    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;
    
    public String getLocationId()
    {
        return this.locationId;
    }
    
    public void setLocationId(String locationId)
    {
        this.locationId = locationId;
    }
    
    public String getName()
    {
        return this.name;
    }
    
    public void setName(String name)
    {
        this.name = name;
    }
    
    public String getAddress()
    {
        return this.address;
    }
    
    public void setAddress(String address)
    {
        this.address = address;
    }
    
    public String getLocationType()
    {
        return this.locationType;
    }
    
    public void setLocationType(String locationType)
    {
        this.locationType = locationType;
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
