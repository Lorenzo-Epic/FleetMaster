package com.nhlstenden.fleetmaster.table;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "\"RouteEvent\"", schema = "fleetmaster")
public class RouteEvent
{
    @Id
    @Size(max = 10)
    @Column(name = "event_id", nullable = false, length = 10)
    private String eventId;
    @Column(name = "event_type", length = Integer.MAX_VALUE)
    private String eventType;
    @Column(name = "occurred_at")
    private OffsetDateTime occurredAt;
    @Column(name = "location_description", length = Integer.MAX_VALUE)
    private String locationDescription;
    @Column(name = "latitude", precision = 10, scale = 7)
    private BigDecimal latitude;
    @Column(name = "longitude", precision = 10, scale = 7)
    private BigDecimal longitude;
    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "order_id", nullable = false)
    private TransportOrder order;
    
    public String getEventId()
    {
        return this.eventId;
    }
    
    public void setEventId(String eventId)
    {
        this.eventId = eventId;
    }
    
    public String getEventType()
    {
        return this.eventType;
    }
    
    public void setEventType(String eventType)
    {
        this.eventType = eventType;
    }
    
    public OffsetDateTime getOccurredAt()
    {
        return this.occurredAt;
    }
    
    public void setOccurredAt(OffsetDateTime occurredAt)
    {
        this.occurredAt = occurredAt;
    }
    
    public String getLocationDescription()
    {
        return this.locationDescription;
    }
    
    public void setLocationDescription(String locationDescription)
    {
        this.locationDescription = locationDescription;
    }
    
    public BigDecimal getLatitude()
    {
        return this.latitude;
    }
    
    public void setLatitude(BigDecimal latitude)
    {
        this.latitude = latitude;
    }
    
    public BigDecimal getLongitude()
    {
        return this.longitude;
    }
    
    public void setLongitude(BigDecimal longitude)
    {
        this.longitude = longitude;
    }
    
    public TransportOrder getOrder()
    {
        return this.order;
    }
    
    public void setOrder(TransportOrder order)
    {
        this.order = order;
    }
}
