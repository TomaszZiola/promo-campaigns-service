package com.tomaszziola.promo_campaigns.campaign;

import java.time.Instant;
import java.util.UUID;

public record CampaignResponse(
        UUID id,
        String name,
        CampaignStatus status,
        Instant createdAt,
        int discountPercent,
        Instant startsAt,
        Instant endsAt
) {

    public static CampaignResponse from(Campaign campaign) {
        return new CampaignResponse(
                campaign.getId(),
                campaign.getName(),
                campaign.getStatus(),
                campaign.getCreatedAt(),
                campaign.getDiscountPercent(),
                campaign.getStartsAt(),
                campaign.getEndsAt()
        );
    }
}
