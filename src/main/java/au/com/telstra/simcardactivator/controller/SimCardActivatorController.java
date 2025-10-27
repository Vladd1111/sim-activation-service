package au.com.telstra.simcardactivator.controller;

import au.com.telstra.simcardactivator.model.SimCardActuatorResponse;
import au.com.telstra.simcardactivator.model.SimCardActivationRequest;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@RestController
public class SimCardActivatorController {
    private static final String ACTUATOR_URL = "http://localhost:8444/actuate";

    @PostMapping("/activate-sim")
    public void activateSim(@RequestBody SimCardActivationRequest request) {
        String iccid = request.getIccid();

        Map<String, String> actuatorPayload = new HashMap<>();
        actuatorPayload.put("iccid", iccid);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, String>> httpEntity = new HttpEntity<>(actuatorPayload, headers);

        RestTemplate restTemplate = new RestTemplate();

        SimCardActuatorResponse actuatorResponse = null;
        try {
            actuatorResponse = restTemplate.postForObject(ACTUATOR_URL, httpEntity, SimCardActuatorResponse.class);
        } catch (Exception e) {
            System.out.println("Activation call failed (HTTP error) for ICCID: " + iccid + " - " + e.getMessage());
            return;
        }

        if (actuatorResponse == null) {
            System.out.println("Activation failed for ICCID: " + iccid + " (no response body)");
            return;
        }

        if (actuatorResponse.isSuccess()) {
            System.out.println("Activation success for ICCID: " + iccid);
        } else {
            System.out.println("Activation failed for ICCID: " + iccid);
        }

    }
}