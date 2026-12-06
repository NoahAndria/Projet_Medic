package com.example;

import org.springframework.stereotype.Component;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.annotation.Queue;
import com.example.service.QrSyncService;

@Component
public class RabbitMQConsumer {
    private final QrSyncService qrSyncService;
    public RabbitMQConsumer(QrSyncService qrSyncService) {
        System.out.println("RabbitMQ Consumer initialized!");
        this.qrSyncService = qrSyncService;
    }

    @RabbitListener(queuesToDeclare = @Queue(
        name = "qr.generation.queue",
        durable = "true"
    ))
    public void receiveMessage(String message) {
        System.out.println("Message received: " + message);
        try{
        String result = qrSyncService.sync(Long.parseLong(message));
        System.out.println("QR code generation result: " + result);
        } catch (NumberFormatException e) {
            System.err.println("Invalid message format. Expected a numeric ID, but got: " + message);
        } catch (Exception e) {
            System.err.println("Error processing message: " + e.getMessage());
        } 

    }
}