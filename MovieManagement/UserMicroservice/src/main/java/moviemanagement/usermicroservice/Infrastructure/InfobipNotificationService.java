package moviemanagement.usermicroservice.Infrastructure;

import moviemanagement.usermicroservice.Domain.Contracts.NotificationService;
import moviemanagement.usermicroservice.Domain.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class InfobipNotificationService implements NotificationService {

    @Value("${infobip.base.url}")
    private String baseUrl;

    @Value("${infobip.api.key}")
    private String apiKey;

    @Value("${infobip.sms.from}")
    private String sender;

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public void sendSmsNotification(User user, String message) {
        String url = baseUrl + "/sms/2/text/advanced";

        Map<String, Object> smsPayload = new HashMap<>();
        Map<String, Object> messageData = new HashMap<>();
        messageData.put("from", sender);
        messageData.put("destinations", List.of(Map.of("to", user.getPhoneNumber())));
        messageData.put("text", message);

        smsPayload.put("messages", List.of(messageData));

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "App " + apiKey);

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(smsPayload, headers);

        try {
            ResponseEntity<String> response = restTemplate.postForEntity(url, request, String.class);
            System.out.println("SMS sent: " + response.getBody());
        } catch (Exception e) {
            System.err.println("Failed to send SMS: " + e.getMessage());
        }
    }
}
