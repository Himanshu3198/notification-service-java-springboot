package com.himanshu.notification.channel;


import com.himanshu.notification.model.NotificationRequestDTO;
import org.springframework.http.HttpEntity;
import org.springframework.http.MediaType;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;


@Component
public class WebhookNotificationChannelImpl implements NotificationChannel{

    private static final String URL = "http://localhost:8080/api/notifications/webhook";
    @Override
    public void sendNotification(NotificationRequestDTO notificationRequestDTO) {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<NotificationRequestDTO> request = new HttpEntity<>(notificationRequestDTO,headers);

        RestTemplate restTemplate = new RestTemplate();

        ResponseEntity<String> response = restTemplate.postForEntity(URL,request, String.class);

        System.out.println("Webhook even sent!");
        System.out.println("status code: "+response.getStatusCode());
        System.out.println("Response body: "+response.getBody());

    }
}
