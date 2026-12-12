package com.nhlstenden.fleetmaster.table;

import jakarta.persistence.*;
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
    @Column(name = "invited_email", length = Integer.MAX_VALUE)
    private String invitedEmail;
    @Column(name = "status", length = Integer.MAX_VALUE)
    private String status;
    @Column(name = "sent_at")
    private OffsetDateTime sentAt;
    @Column(name = "accepted_at")
    private OffsetDateTime acceptedAt;
    @Column(name = "expires_at")
    private OffsetDateTime expiresAt;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sender_company_id")
    private Company senderCompany;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "accpeted_company_id")
    private Company accpetedCompany;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id")
    private Company company;
    
    public String getInvitationId()
    {
        return this.invitationId;
    }
    
    public void setInvitationId(String invitationId)
    {
        this.invitationId = invitationId;
    }
    
    public String getInvitedEmail()
    {
        return this.invitedEmail;
    }
    
    public void setInvitedEmail(String invitedEmail)
    {
        this.invitedEmail = invitedEmail;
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
    
    public Company getSenderCompany()
    {
        return this.senderCompany;
    }
    
    public void setSenderCompany(Company senderCompany)
    {
        this.senderCompany = senderCompany;
    }
    
    public Company getAccpetedCompany()
    {
        return this.accpetedCompany;
    }
    
    public void setAccpetedCompany(Company accpetedCompany)
    {
        this.accpetedCompany = accpetedCompany;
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
