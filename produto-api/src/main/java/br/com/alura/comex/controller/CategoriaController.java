package br.com.alura.comex.controller;

import java.util.List;
import java.util.Properties;
import java.util.concurrent.ExecutionException;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.apache.kafka.common.serialization.StringSerializer;

import br.com.alura.comex.model.Categoria;
import br.com.alura.comex.repository.CategoriaRepository;
import br.com.alura.comex.service.RequestCategoriaDTO;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaRepository repository;

    @PostMapping
    // RequestCategoria -> A anotação @RequesttBody faz com que o objeto
    // RequestCategoriaDTO seja populado com os campos vindos da requisição HTTP
    public ResponseEntity<Object> cadastrar(@RequestBody @Valid RequestCategoriaDTO request, BindingResult result) throws InterruptedException, ExecutionException {

        if (result.hasErrors()) {
            FieldError fieldError = result.getFieldError();
            if (fieldError != null) {
                String mensagem = fieldError.getDefaultMessage();
                return new ResponseEntity<>(mensagem, HttpStatus.BAD_REQUEST);
            } else {
                return new ResponseEntity<>("Erro Genérico", HttpStatus.BAD_REQUEST);
            }
        }

        Categoria categoria = request.toCategoria();
        repository.save(categoria);

        var properties = new Properties();
        properties.setProperty(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, "127.0.0.1:9092");
        properties.setProperty(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());
        properties.setProperty(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());

        var producer = new KafkaProducer<String, String>(properties);

        var subject = "nova_categoria";
        var payload = categoria.getNome();
        var record = new ProducerRecord<>("COMEX_NOVA_CATEGORIA", subject, payload);
        producer.send(record, (data, ex) -> {
            if(ex != null ) {
                ex.printStackTrace();
                return;
            } 
            System.out.println("sucesso enviando " + data.topic() + ":::partition " + data.partition() + "/ offset " + data.offset() + "/ timestamp " + data.timestamp());
        }).get();
        producer.close();

        return new ResponseEntity<>(categoria, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<Categoria>> listarTodas() {
        List<Categoria> categorias = repository.findAll();
        return ResponseEntity.ok(categorias);
    }

}
