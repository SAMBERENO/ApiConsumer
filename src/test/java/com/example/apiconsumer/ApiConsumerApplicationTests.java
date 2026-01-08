package com.example.apiconsumer;

import com.github.tomakehurst.wiremock.WireMockServer;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ApiConsumerApplicationTests {

    static WireMockServer wireMock;

    @Autowired
    MockMvc mockMvc;

    @BeforeAll
    static void beforeAll() {
        wireMock = new WireMockServer(0);
        wireMock.start();
        configureFor("localhost", wireMock.port());
    }

    @AfterAll
    static void afterAll() {
        wireMock.stop();
    }

    @DynamicPropertySource
    static void props(DynamicPropertyRegistry registry) {
        registry.add("github.api.base-url",
                () -> "http://localhost:" + wireMock.port());
    }

    @Test
    void userNotFound() throws Exception {
        wireMock.stubFor(get(urlEqualTo("/users/notExistingUser/repos"))
                .willReturn(aResponse()
                        .withStatus(404)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"message\":\"User not found\"}")));

        mockMvc.perform(org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get("/repos").param("login", "notExistingUser"))
                .andExpect(status().isNotFound())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("User not found")));
    }

    @Test
    void noForkRepo() throws Exception {
        wireMock.stubFor(get(urlEqualTo("/users/octo/repos"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("""
                        [
                          { "name": "repo-A", "fork": false, "owner": { "login": "octo" } },
                          { "name": "repo-FORK", "fork": true, "owner": { "login": "octo" } }
                        ]
                        """)));

        wireMock.stubFor(get(urlEqualTo("/repos/octo/repo-A/branches"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("""
                        [
                          { "name": "main", "commit": { "sha": "aaa111" } },
                          { "name": "dev",  "commit": { "sha": "bbb222" } }
                        ]
                        """)));

        mockMvc.perform(org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get("/repos").param("login", "octo"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.not(org.hamcrest.Matchers.containsString("repo-FORK"))))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("repo-A")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("octo")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("main")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("aaa111")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("dev")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("bbb222")));
    }
}
