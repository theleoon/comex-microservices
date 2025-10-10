package br.com.alura.comex.service;

import br.com.alura.comex.config.RabbitMQConfig;
import br.com.alura.events.AuthEventDTO;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthEventPublisher {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    public void publishAuthEvent(AuthEventDTO event) {
   
        String routingKey = "auth.user." + event.tipo().toString().toLowerCase();
        
        System.out.println("Publicando evento de autenticação com routing key: " + routingKey);
        
        rabbitTemplate.convertAndSend(RabbitMQConfig.AUTH_EXCHANGE_NAME, routingKey, event);
    }
}