package service;

import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.MessageProperties;

import java.nio.charset.StandardCharsets;

public class RabbitMQService {

 

    public void publish(String message) throws Exception {

        ConnectionFactory factory = new ConnectionFactory();

        factory.setHost("localhost");
        factory.setPort(5672);
        factory.setUsername("guest");
        factory.setPassword("guest");

        try (
            Connection connection = factory.newConnection();
            Channel channel = connection.createChannel()
        ) {

            channel.queueDeclare("qr.generation.queue",true,false,false,null);

            channel.basicPublish( "", "qr.generation.queue", MessageProperties.PERSISTENT_TEXT_PLAIN,message.getBytes(StandardCharsets.UTF_8));

            System.out.println("Message published: " + message);
        }
    }
}