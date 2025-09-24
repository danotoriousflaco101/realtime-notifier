package com.flaco.realtime_notifier.controller;

import com.flaco.realtime_notifier.dto.NotificationDTO;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController // 1. Change to @RestController
public class NotificationController {

    private final SimpMessagingTemplate messagingTemplate;

    // 2. Inject the template
    public NotificationController(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    /**
     * This method still handles messages sent directly via WebSocket from a client.
     */
    @MessageMapping("/notify")
    @SendTo("/topic/notifications")
    public NotificationDTO handleNotificationFromClient(NotificationDTO message) {
        return new NotificationDTO("Server received: " + message.getContent());
    }

    /**
     * 3. This is our new REST endpoint.
     * It accepts a POST request and broadcasts the message to all WebSocket clients.
     */
    @PostMapping("/api/broadcast")
    public void broadcastNotification(@RequestBody NotificationDTO notification) {
        // Use the template to send a message to a specific STOMP destination
        this.messagingTemplate.convertAndSend("/topic/notifications", notification);
    }
}