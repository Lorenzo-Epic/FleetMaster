package com.nhlstenden.fleetmaster.table;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;

@Entity
@Table(name = "\"Invoice\"", schema = "fleetmaster")
public class Invoice
{
    @Id
    @Size(max = 10)
    @Column(name = "invoice_id", nullable = false, length = 10)
    private String invoiceId;
    @Column(name = "invoice_date")
    private LocalDate invoiceDate;
    @Column(name = "due_date")
    private LocalDate dueDate;
    @Column(name = "billing_period_start")
    private LocalDate billingPeriodStart;
    @Column(name = "blling_period_end")
    private LocalDate bllingPeriodEnd;
    @Column(name = "subtotal", precision = 12, scale = 2)
    private BigDecimal subtotal;
    @Column(name = "discount_amount", precision = 12, scale = 2)
    private BigDecimal discountAmount;
    @Column(name = "total_amount", precision = 12, scale = 2)
    private BigDecimal totalAmount;
    @Column(name = "payment_status", length = Integer.MAX_VALUE)
    private String paymentStatus;
    @Column(name = "paid_at")
    private OffsetDateTime paidAt;
    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "subscription_id", nullable = false)
    private Subscription subscription;
    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "discount_award_id", nullable = false)
    private DiscountAward discountAward;
    
    public String getInvoiceId()
    {
        return this.invoiceId;
    }
    
    public void setInvoiceId(String invoiceId)
    {
        this.invoiceId = invoiceId;
    }
    
    public LocalDate getInvoiceDate()
    {
        return this.invoiceDate;
    }
    
    public void setInvoiceDate(LocalDate invoiceDate)
    {
        this.invoiceDate = invoiceDate;
    }
    
    public LocalDate getDueDate()
    {
        return this.dueDate;
    }
    
    public void setDueDate(LocalDate dueDate)
    {
        this.dueDate = dueDate;
    }
    
    public LocalDate getBillingPeriodStart()
    {
        return this.billingPeriodStart;
    }
    
    public void setBillingPeriodStart(LocalDate billingPeriodStart)
    {
        this.billingPeriodStart = billingPeriodStart;
    }
    
    public LocalDate getBllingPeriodEnd()
    {
        return this.bllingPeriodEnd;
    }
    
    public void setBllingPeriodEnd(LocalDate bllingPeriodEnd)
    {
        this.bllingPeriodEnd = bllingPeriodEnd;
    }
    
    public BigDecimal getSubtotal()
    {
        return this.subtotal;
    }
    
    public void setSubtotal(BigDecimal subtotal)
    {
        this.subtotal = subtotal;
    }
    
    public BigDecimal getDiscountAmount()
    {
        return this.discountAmount;
    }
    
    public void setDiscountAmount(BigDecimal discountAmount)
    {
        this.discountAmount = discountAmount;
    }
    
    public BigDecimal getTotalAmount()
    {
        return this.totalAmount;
    }
    
    public void setTotalAmount(BigDecimal totalAmount)
    {
        this.totalAmount = totalAmount;
    }
    
    public String getPaymentStatus()
    {
        return this.paymentStatus;
    }
    
    public void setPaymentStatus(String paymentStatus)
    {
        this.paymentStatus = paymentStatus;
    }
    
    public OffsetDateTime getPaidAt()
    {
        return this.paidAt;
    }
    
    public void setPaidAt(OffsetDateTime paidAt)
    {
        this.paidAt = paidAt;
    }
    
    public Subscription getSubscription()
    {
        return this.subscription;
    }
    
    public void setSubscription(Subscription subscription)
    {
        this.subscription = subscription;
    }
    
    public DiscountAward getDiscountAward()
    {
        return this.discountAward;
    }
    
    public void setDiscountAward(DiscountAward discountAward)
    {
        this.discountAward = discountAward;
    }
}
