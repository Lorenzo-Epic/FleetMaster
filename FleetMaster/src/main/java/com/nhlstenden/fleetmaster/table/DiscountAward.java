package com.nhlstenden.fleetmaster.table;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "\"DiscountAward\"", schema = "fleetmaster")
public class DiscountAward
{
    @Id
    @Size(max = 10)
    @Column(name = "discount_award_id", nullable = false, length = 10)
    private String discountAwardId;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id")
    private Company company;
    @Column(name = "discount_percentage", precision = 5, scale = 2)
    private BigDecimal discountPercentage;
    @Column(name = "valid_from")
    private OffsetDateTime validFrom;
    @Column(name = "valid_until")
    private OffsetDateTime validUntil;
    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "invitation_id", nullable = false)
    private Invitation invitation;
    @OneToMany
    @JoinColumn(name = "discount_award_id")
    private Set<Invoice> invoices = new LinkedHashSet<>();
    
    public String getDiscountAwardId()
    {
        return this.discountAwardId;
    }
    
    public void setDiscountAwardId(String discountAwardId)
    {
        this.discountAwardId = discountAwardId;
    }
    
    public Company getCompany()
    {
        return this.company;
    }
    
    public void setCompany(Company company)
    {
        this.company = company;
    }
    
    public BigDecimal getDiscountPercentage()
    {
        return this.discountPercentage;
    }
    
    public void setDiscountPercentage(BigDecimal discountPercentage)
    {
        this.discountPercentage = discountPercentage;
    }
    
    public OffsetDateTime getValidFrom()
    {
        return this.validFrom;
    }
    
    public void setValidFrom(OffsetDateTime validFrom)
    {
        this.validFrom = validFrom;
    }
    
    public OffsetDateTime getValidUntil()
    {
        return this.validUntil;
    }
    
    public void setValidUntil(OffsetDateTime validUntil)
    {
        this.validUntil = validUntil;
    }
    
    public Invitation getInvitation()
    {
        return this.invitation;
    }
    
    public void setInvitation(Invitation invitation)
    {
        this.invitation = invitation;
    }
    
    public Set<Invoice> getInvoices()
    {
        return this.invoices;
    }
    
    public void setInvoices(Set<Invoice> invoices)
    {
        this.invoices = invoices;
    }
}
