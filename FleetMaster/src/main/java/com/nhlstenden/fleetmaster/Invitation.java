package com.nhlstenden.fleetmaster;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Size;

import java.time.OffsetDateTime;

@Entity
@Table(name = "\"Invitation\"", schema = "fleetmaster")
public class Invitation
{
    @Id
    @Size(max = 10)
    @Column(name = "invitation_id", nullable = false, length = 10)
    private String invitationId;
    @Column(name = "invited_emal", length = Integer.MAX_VALUE)
    private String invitedEmal;
    @Column(name = "status", length = Integer.MAX_VALUE)
    private String status;
    @Column(name = "sent_at")
    private OffsetDateTime sentAt;
    @Column(name = "accepted_at")
    private OffsetDateTime acceptedAt;
    @Column(name = "expires_at")
    private OffsetDateTime expiresAt;
    
    public String getInvitationId()
    {
        return this.invitationId;
    }
    
    public void setInvitationId(String invitationId)
    {
        this.invitationId = invitationId;
    }
    
    public String getInvitedEmal()
    {
        return this.invitedEmal;
    }
    
    public void setInvitedEmal(String invitedEmal)
    {
        this.invitedEmal = invitedEmal;
    }
    
    public String getStatus()
    {
        return this.status;
    }
    
    public void setStatus(String status)
    {
        this.status = status;
    }
    
    public OffsetDateTime getSentAt()
    {
        return this.sentAt;
    }
    
    public void setSentAt(OffsetDateTime sentAt)
    {
        this.sentAt = sentAt;
    }
    
    public OffsetDateTime getAcceptedAt()
    {
        return this.acceptedAt;
    }
    
    public void setAcceptedAt(OffsetDateTime acceptedAt)
    {
        this.acceptedAt = acceptedAt;
    }
    
    public OffsetDateTime getExpiresAt()
    {
        return this.expiresAt;
    }
    
    public void setExpiresAt(OffsetDateTime expiresAt)
    {
        this.expiresAt = expiresAt;
    }
}
