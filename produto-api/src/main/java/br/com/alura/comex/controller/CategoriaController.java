package br.com.alura.comex.controller;

import java.util.Map;
import java.util.Properties;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.alura.comex.dto.request.CadastrarCategoriaRequest;
import br.com.alura.comex.http.UsuarioClient;
import br.com.alura.comex.service.CategoriaService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @Autowired
    private UsuarioClient usuarioClient;

    @PostMapping
    @Transactional
    @CircuitBreaker(name = "validarToken", fallbackMethod = "")
    public ResponseEntity<String> cadastra(@RequestBody @Valid CadastrarCategoriaRequest cadastrarCategoria,
            BindingResult result) {

        if (result.hasErrors()) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        if (!usuarioClient.tokenValido()) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        }

        try {
            categoriaService.cadastrar(cadastrarCategoria);
        } catch (Exception e) {
            System.err.println(e);
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }

        KafkaProducer kafkaProducer = new KafkaProducer<String, String>(properties());

        ProducerRecord producerRecord = new ProducerRecord<>("PRODUTO_CATEGORIA_CRIADA", cadastrarCategoria.getNome());

        try {
            kafkaProducer.send(producerRecord).get();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    private Properties properties() {
        Properties properties = new Properties();
        properties.setProperty(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, "127.0.0.1:9092");
        properties.setProperty(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());
        properties.setProperty(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());
        return properties;
    }
}
