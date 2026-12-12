package com.nhlstenden.fleetmaster.table;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "\"UserPreference\"", schema = "fleetmaster")
public class UserPreference
{
    @Id
    @Column(name = "preference_key", nullable = false, length = Integer.MAX_VALUE)
    private String preferenceKey;
    @Column(name = "preference_value", length = Integer.MAX_VALUE)
    private String preferenceValue;
    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private UserAccount user;
    
    public String getPreferenceKey()
    {
        return this.preferenceKey;
    }
    
    public void setPreferenceKey(String preferenceKey)
    {
        this.preferenceKey = preferenceKey;
    }
    
    public String getPreferenceValue()
    {
        return this.preferenceValue;
    }
    
    public void setPreferenceValue(String preferenceValue)
    {
        this.preferenceValue = preferenceValue;
    }
    
    public UserAccount getUser()
    {
        return this.user;
    }
    
    public void setUser(UserAccount user)
    {
        this.user = user;
    }
}
