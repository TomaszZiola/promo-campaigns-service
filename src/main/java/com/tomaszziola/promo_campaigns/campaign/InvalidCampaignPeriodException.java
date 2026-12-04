package com.tomaszziola.promo_campaigns.campaign;

public class InvalidCampaignPeriodException extends RuntimeException {

    public InvalidCampaignPeriodException() {
        super("endsAt must be after startsAt");
    }
}
