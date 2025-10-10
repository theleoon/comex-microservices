package br.com.alura.produto.service; 

import br.com.alura.events.AuthEventDTO;
import br.com.alura.produto.config.RabbitMQConfig;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class AuthEventListener {

    
    @RabbitListener(queues = RabbitMQConfig.AUTH_QUEUE_NAME)
    public void receiveAuthEvent(AuthEventDTO event) {
        System.out.println("==========================================");
        System.out.println("Evento de Autenticação Recebido na PRODUTO-API!");
        System.out.println("Token: " + event.token());
        System.out.println("Nome: " + event.nome());
        System.out.println("Status: " + event.status());
        System.out.println("Tipo: " + event.tipo());
        System.out.println("==========================================");
        

    }
}