package com.tomaszziola.promo_campaigns;

import org.springframework.boot.SpringApplication;

public class TestPromoCampaignsApplication {

	public static void main(String[] args) {
		SpringApplication.from(PromoCampaignsApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
