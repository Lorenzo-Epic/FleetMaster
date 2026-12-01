package com.nhlstenden.fleetmaster;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigInteger;
import java.time.LocalDate;

@Entity
@Table(name = "Invoice")
public class Invoice
{
    @Id
    @GeneratedValue
    private LocalDate date;
    private LocalDate dueDate;
    private LocalDate billingPeriodStart;
    private LocalDate billingPeriodEnd;
    private BigInteger subtotal;
    private float percentageOfDiscountApplied;
    private BigInteger totalAmount;
    private String paymentStatus;
    private LocalDate paymentDate;
    
    protected Invoice()
    {
    }
    
    public Invoice(LocalDate date, LocalDate dueDate, LocalDate billingPeriodStart, LocalDate billingPeriodEnd, BigInteger subtotal, float percentageOfDiscountApplied, BigInteger totalAmount, String paymentStatus, LocalDate paymentDate)
    {
        this.date = date;
        this.dueDate = dueDate;
        this.billingPeriodStart = billingPeriodStart;
        this.billingPeriodEnd = billingPeriodEnd;
        this.subtotal = subtotal;
        this.percentageOfDiscountApplied = percentageOfDiscountApplied;
        this.totalAmount = totalAmount;
        this.paymentStatus = paymentStatus;
        this.paymentDate = paymentDate;
    }
    
    public LocalDate getDate()
    {
        return this.date;
    }
    
    public void setDate(LocalDate date)
    {
        if (date == null)
        {
            throw new IllegalArgumentException("date cannot be null");
        }
        
        this.date = date;
    }
    
    public LocalDate getDueDate()
    {
        return this.dueDate;
    }
    
    public void setDueDate(LocalDate dueDate)
    {
        if (dueDate == null)
        {
            throw new IllegalArgumentException("dueDate cannot be null");
        }
        
        this.dueDate = dueDate;
    }
    
    public LocalDate getBillingPeriodStart()
    {
        return this.billingPeriodStart;
    }
    
    public void setBillingPeriodStart(LocalDate billingPeriodStart)
    {
        if (billingPeriodStart == null)
        {
            throw new IllegalArgumentException("billingPeriodStart cannot be null");
        }
        
        this.billingPeriodStart = billingPeriodStart;
    }
    
    public LocalDate getBillingPeriodEnd()
    {
        return this.billingPeriodEnd;
    }
    
    public void setBillingPeriodEnd(LocalDate billingPeriodEnd)
    {
        if (billingPeriodEnd == null)
        {
            throw new IllegalArgumentException("billingPeriodEnd cannot be null");
        }
        
        this.billingPeriodEnd = billingPeriodEnd;
    }
    
    public BigInteger getSubtotal()
    {
        return this.subtotal;
    }
    
    public void setSubtotal(BigInteger subtotal)
    {
        if (subtotal == null)
        {
            throw new IllegalArgumentException("subtotal cannot be null");
        }
        if (subtotal.signum() < 0)
        {
            throw new IllegalArgumentException("subtotal cannot be less than 0");
        }
        
        this.subtotal = subtotal;
    }
    
    public float getPercentageOfDiscountApplied()
    {
        return this.percentageOfDiscountApplied;
    }
    
    public void setPercentageOfDiscountApplied(float percentageOfDiscountApplied)
    {
        if (percentageOfDiscountApplied < 0)
        {
            throw new IllegalArgumentException("percentageOfDiscountApplied cannot be less than 0");
        }
        
        this.percentageOfDiscountApplied = percentageOfDiscountApplied;
    }
    
    public BigInteger getTotalAmount()
    {
        return this.totalAmount;
    }
    
    public void setTotalAmount(BigInteger totalAmount)
    {
        if (totalAmount == null)
        {
            throw new IllegalArgumentException("totalAmount cannot be null");
        }
        if (totalAmount.signum() < 0)
        {
            throw new IllegalArgumentException("totalAmount cannot be less than 0");
        }
        
        this.totalAmount = totalAmount;
    }
    
    public String getPaymentStatus()
    {
        return this.paymentStatus;
    }
    
    public void setPaymentStatus(String paymentStatus)
    {
        if (paymentStatus == null || paymentStatus.isBlank())
        {
            throw new IllegalArgumentException("paymentStatus cannot be null or blank");
        }
        
        this.paymentStatus = paymentStatus;
    }
    
    public LocalDate getPaymentDate()
    {
        return this.paymentDate;
    }
    
    public void setPaymentDate(LocalDate paymentDate)
    {
        if (paymentDate == null)
        {
            throw new IllegalArgumentException("paymentDate cannot be null");
        }
        
        this.paymentDate = paymentDate;
    }
}
