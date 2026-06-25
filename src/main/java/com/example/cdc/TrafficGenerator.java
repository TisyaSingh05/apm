package com.example.cdc;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class TrafficGenerator {

    private final RestClient restClient = RestClient.create();

    @Scheduled(fixedRate = 5000)
    public void generateTraffic() {

        call("/hello");
        call("/slow");
        call("/error");
    }

    private void call(String endpoint) {
        try {
            restClient.get()
                    .uri("http://localhost:8080" + endpoint)
                    .retrieve()
                    .toBodilessEntity();

            System.out.println("Called " + endpoint);

        } catch (Exception e) {
            System.out.println("Request failed: " + endpoint);
        }
    }
}