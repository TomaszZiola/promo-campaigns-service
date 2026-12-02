package com.tomaszziola.promo_campaigns.campaign;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.util.UUID;

import static com.tomaszziola.promo_campaigns.campaign.CampaignStatus.DRAFT;
import static jakarta.persistence.EnumType.STRING;

@Entity
@Table(name = "campaign")
public class Campaign {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String name;

    private int discountPercent;

    private Instant startsAt;

    private Instant endsAt;

    @Enumerated(STRING)
    private CampaignStatus status;

    @Column(updatable = false)
    @CreationTimestamp()
    private Instant createdAt;

    @Version
    private Long version;

    protected Campaign() {
    }

    public Campaign(String name, int discountPercent, Instant startsAt, Instant endsAt) {
        if (!endsAt.isAfter(startsAt)) {
            throw new IllegalArgumentException("endsAt must be after startsAt");
        }
        this.name = name;
        this.discountPercent = discountPercent;
        this.startsAt = startsAt;
        this.endsAt = endsAt;
        this.status = DRAFT;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getDiscountPercent() {
        return discountPercent;
    }

    public Instant getStartsAt() {
        return startsAt;
    }

    public Instant getEndsAt() {
        return endsAt;
    }

    public CampaignStatus getStatus() {
        return status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Long getVersion() {
        return version;
    }
}
