package br.com.alura.produto.kafka;

import br.com.alura.produto.controller.RequestCategoriaDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class CategoriaProducer {

    private static final Logger logger = LoggerFactory.getLogger(CategoriaProducer.class);


    @Value("${topic.name.categoria}")
    private String topicName;

    @Autowired
    private KafkaTemplate<String, RequestCategoriaDto> kafkaTemplate;

    public void enviarMensagem(RequestCategoriaDto categoriaDto) {
        logger.info("Enviando evento de nova categoria para o tópico {}: {}", topicName, categoriaDto.nome());
        kafkaTemplate.send(topicName, categoriaDto);
    }
}