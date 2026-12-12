package com.nhlstenden.fleetmaster.table;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.OffsetDateTime;

@Entity
@Table(name = "\"LoadingActivity\"", schema = "fleetmaster")
public class LoadingActivity
{
    @Id
    @Size(max = 10)
    @Column(name = "activity_id", nullable = false, length = 10)
    private String activityId;
    @Column(name = "activity_type", length = Integer.MAX_VALUE)
    private String activityType;
    @NotNull
    @Column(name = "occurred_at", nullable = false)
    private OffsetDateTime occurredAt;
    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "location_id", nullable = false)
    private Location location;

//    TODO Maybe implement the references here too?
    
    public String getActivityId()
    {
        return this.activityId;
    }
    
    public void setActivityId(String activityId)
    {
        this.activityId = activityId;
    }
    
    public String getActivityType()
    {
        return this.activityType;
    }
    
    public void setActivityType(String activityType)
    {
        this.activityType = activityType;
    }
    
    public OffsetDateTime getOccurredAt()
    {
        return this.occurredAt;
    }
    
    public void setOccurredAt(OffsetDateTime occurredAt)
    {
        this.occurredAt = occurredAt;
    }
    
    public Location getLocation()
    {
        return this.location;
    }
    
    public void setLocation(Location location)
    {
        this.location = location;
    }
}
