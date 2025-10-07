package br.com.alura.comex.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.alura.comex.dto.request.CadastrarProdutosRequest;
import br.com.alura.comex.http.UsuarioClient;
import br.com.alura.comex.service.ProdutoService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @Autowired
    private UsuarioClient usuarioClient;

    @PostMapping
    @Transactional
    @CircuitBreaker(name = "validarToken", fallbackMethod = "")
    public ResponseEntity<String> cadastra(@RequestBody @Valid CadastrarProdutosRequest body, BindingResult result) {
        if (!usuarioClient.tokenValido()) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        }
        if (result.hasErrors()) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        return produtoService.cadastrar(body);

    }

}
