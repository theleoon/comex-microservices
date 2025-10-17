package br.com.alura.produto.service;

import br.com.alura.produto.controller.RequestCategoriaDto;
import br.com.alura.produto.kafka.CategoriaProducer;
import br.com.alura.produto.model.Categoria;
import br.com.alura.produto.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository repository;
    @Autowired
    private CategoriaProducer categoriaProducer;

    public void cadastrar(Categoria categoria) {

        repository.save(categoria);


        var payload = new RequestCategoriaDto(categoria.getNome());

        categoriaProducer.enviarMensagem(payload);
    }

    public Optional<Categoria> findById(Long idCategoria) {
        return repository.findById(idCategoria);
    }
}