package br.com.alura.comex.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import br.com.alura.comex.service.ClienteService;
import br.com.alura.comex.model.Cliente;
import br.com.alura.comex.model.RequestClienteDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.net.URI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteService service;

    @GetMapping
    public Page<RequestClienteDTO> listar(@PageableDefault(size = 10) Pageable paginacao) {
        return service.obterTodos(paginacao);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RequestClienteDTO> detalhar(@PathVariable @NotNull Long id) {
        RequestClienteDTO dto = service.obterPorId(id);
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<Cliente> cadastrar(@RequestBody @Valid RequestClienteDTO dto,
            UriComponentsBuilder uriBuilder) {
        Cliente cliente = service.criarCliente(dto);
        URI endereco = uriBuilder.path("/clientes/{id}").buildAndExpand(cliente.getId()).toUri();

        return ResponseEntity.created(endereco).body(cliente);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RequestClienteDTO> atualizar(@PathVariable @NotNull Long id,
            @RequestBody @Valid RequestClienteDTO dto) {
        RequestClienteDTO atualizado = service.atualizarCliente(id, dto);
        return ResponseEntity.ok(atualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<RequestClienteDTO> remover(@PathVariable @NotNull Long id) {
        service.excluirCliente(id);
        return ResponseEntity.noContent().build();
    }
}
