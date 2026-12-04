package com.tomaszziola.promo_campaigns.campaign;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class CampaignService {

    private final CampaignRepository repository;

    public CampaignService(final CampaignRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public CampaignResponse create(CreateCampaignRequest request) {
        var campaign = new Campaign(
                request.name(),
                request.discountPercent(),
                request.startsAt(),
                request.endsAt()
        );

        return CampaignResponse.from(repository.saveAndFlush(campaign));
    }

    @Transactional(readOnly = true)
    public CampaignResponse getById(UUID id) {
        var campaign = repository.findById(id).orElseThrow(() -> new CampaignNotFoundException(id));
        return CampaignResponse.from(campaign);
    }

    @Transactional(readOnly = true)
    public Page<CampaignResponse> findAll(Pageable pageable) {
        return repository.findAll(pageable)
                .map(CampaignResponse::from);
    }
}
