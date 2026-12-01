package com.tomaszziola.promo_campaigns.campaign;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.Instant;

public record CreateCampaignRequest(
        @Size(max = 255)
        @NotBlank
        String name,
        @Min(1)
        @Max(100)
        int discountPercent,
        @NotNull
        Instant startsAt,
        @NotNull
        Instant endsAt
) {
}
