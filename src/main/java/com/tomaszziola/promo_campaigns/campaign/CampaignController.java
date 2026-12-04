package com.tomaszziola.promo_campaigns.campaign;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.UUID;

@RestController
@RequestMapping(path = "/campaigns")
public class CampaignController {

    private final CampaignService service;

    public CampaignController(CampaignService service) {
        this.service = service;
    }

    @GetMapping(path = "/{id}")
    public CampaignResponse getCampaign(@PathVariable UUID id) {
        return service.getById(id);
    }

    @GetMapping
    public Page<CampaignResponse> getCampaigns(
            @PageableDefault(
                    size = 20, sort = "createdAt", direction = Sort.Direction.DESC
            ) Pageable pageable
    ) {
        return service.findAll(pageable);
    }

    @PostMapping
    public ResponseEntity<CampaignResponse> postCampaign(@Valid @RequestBody CreateCampaignRequest request) {
        var response = service.create(request);
        return ResponseEntity.created(URI.create("/campaigns/" + response.id())).body(response);
    }
}
