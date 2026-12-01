package com.nhlstenden.fleetmaster;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Location")
public class Location
{
    @Id
    @GeneratedValue
    private String name;
    private String address;
    private String locationType;
    
    protected Location()
    {
    }
    
    public Location(String name, String address, String locationType)
    {
        this.name = name;
        this.address = address;
        this.locationType = locationType;
    }
}
