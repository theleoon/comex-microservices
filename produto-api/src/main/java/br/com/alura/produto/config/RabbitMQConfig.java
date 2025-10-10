package br.com.alura.produto.config; 

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String AUTH_EXCHANGE_NAME = "auth.exchange";
    public static final String AUTH_QUEUE_NAME = "auth-events.queue.produto-api";

    @Bean
    public TopicExchange authExchange() {
        return new TopicExchange(AUTH_EXCHANGE_NAME);
    }

    @Bean
    public Queue authQueue() {
        return new Queue(AUTH_QUEUE_NAME, true); 
    }

    @Bean
    public Binding authBinding(Queue authQueue, TopicExchange authExchange) {
    
        return BindingBuilder.bind(authQueue).to(authExchange).with("auth.user.#");
    }

    @Bean
    public Jackson2JsonMessageConverter messageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}