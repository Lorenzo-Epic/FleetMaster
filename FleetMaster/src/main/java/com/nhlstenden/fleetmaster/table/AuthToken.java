package com.nhlstenden.fleetmaster.table;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.OffsetDateTime;

@Entity
@Table(name = "\"AuthToken\"", schema = "fleetmaster")
public class AuthToken
{
    @Id
    @Size(max = 10)
    @Column(name = "token_id", nullable = false, length = 10)
    private String tokenId;
    @NotNull
    @Column(name = "token_hash", nullable = false, length = Integer.MAX_VALUE)
    private String tokenHash;
    @Column(name = "purpose", length = Integer.MAX_VALUE)
    private String purpose;
    @Column(name = "expires_at")
    private OffsetDateTime expiresAt;
    @NotNull
    @Column(name = "used_at", nullable = false)
    private OffsetDateTime usedAt;
    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private UserAccount user;
    
    public String getTokenId()
    {
        return this.tokenId;
    }
    
    public void setTokenId(String tokenId)
    {
        this.tokenId = tokenId;
    }
    
    public String getTokenHash()
    {
        return this.tokenHash;
    }
    
    public void setTokenHash(String tokenHash)
    {
        this.tokenHash = tokenHash;
    }
    
    public String getPurpose()
    {
        return this.purpose;
    }
    
    public void setPurpose(String purpose)
    {
        this.purpose = purpose;
    }
    
    public OffsetDateTime getExpiresAt()
    {
        return this.expiresAt;
    }
    
    public void setExpiresAt(OffsetDateTime expiresAt)
    {
        this.expiresAt = expiresAt;
    }
    
    public OffsetDateTime getUsedAt()
    {
        return this.usedAt;
    }
    
    public void setUsedAt(OffsetDateTime usedAt)
    {
        this.usedAt = usedAt;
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
