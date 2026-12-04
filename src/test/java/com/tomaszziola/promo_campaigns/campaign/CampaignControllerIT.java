package com.tomaszziola.promo_campaigns.campaign;

import com.tomaszziola.promo_campaigns.TestcontainersConfiguration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.CREATED;
import static org.springframework.http.HttpStatus.OK;
import static org.springframework.http.MediaType.APPLICATION_JSON;

@SpringBootTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
public class
CampaignControllerIT {

    @Autowired
    MockMvcTester mvc;

    @Autowired
    CampaignRepository repository;

    @BeforeEach
    void cleanDatabase() {
        repository.deleteAll();
    }

    @Test
    void shouldCreateAndReturnCampaign() {
        var body = """
                {
                "name": "Winter sale",
                "discountPercent": 20,
                "startsAt": "2027-01-01T00:00:00Z",
                "endsAt": "2027-01-31T00:00:00Z"
                }
                """;

        var created = mvc.post().uri("/campaigns")
                .contentType(APPLICATION_JSON)
                .content(body)
                .exchange();

        assertThat(created).hasStatus(CREATED);

        var location = created.getResponse().getHeader("Location");
        assertThat(location).startsWith("/campaigns/");

        var fetched = mvc.get().uri(location).exchange();

        assertThat(fetched).hasStatus(OK);
        assertThat(fetched).bodyJson().extractingPath("$.name").isEqualTo("Winter sale");
    }

    @Test
    void shouldReturnBadRequestWhenEndsAtBeforeStartsAt() {
        var body = """
                {
                "name": "Winter sale",
                "discountPercent": 20,
                "startsAt": "2027-02-01T00:00:00Z",
                "endsAt": "2027-01-31T00:00:00Z"
                }
                """;

        var response = mvc.post().uri("/campaigns")
                .contentType(APPLICATION_JSON)
                .content(body)
                .exchange();

        assertThat(response).hasStatus(BAD_REQUEST);
        assertThat(response).bodyJson()
                .extractingPath("$.detail")
                .isEqualTo("endsAt must be after startsAt");
    }

    @Test
    void shouldReturnPageOfCampaigns() {
        createCampaign("Spring sale");
        createCampaign("Summer sale");

        var response = mvc.get()
                .uri("/campaigns?page=0&size=10&sort=createdAt,desc")
                .exchange();

        assertThat(response).hasStatus(OK);
        assertThat(response).bodyJson()
                .extractingPath("$.content[*].name")
                .asArray()
                .containsExactly("Summer sale", "Spring sale");
    }

    private void createCampaign(String name) {
        var body = """
                      {
                  "name": "%s",
                  "discountPercent": 10,
                  "startsAt": "2027-01-01T00:00:00Z",
                  "endsAt": "2027-01-31T00:00:00Z"
                }
                """.formatted(name);

        var response = mvc.post().uri("/campaigns")
                .contentType(APPLICATION_JSON)
                .content(body)
                .exchange();

        assertThat(response).hasStatus(CREATED);
    }
}
