package br.com.alura.comex.service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import br.com.alura.comex.model.Cliente;
import br.com.alura.comex.model.RequestClienteDTO;
import br.com.alura.comex.repository.ClienteRepository;
import jakarta.persistence.EntityNotFoundException;

@Service
public class ClienteService {

    @Autowired
    ClienteRepository clienteRepository;

    @Autowired
    ModelMapper modelMapper;

    public Page<RequestClienteDTO> obterTodos(Pageable paginacao) {
        return clienteRepository
                .findAll(paginacao)
                .map(p -> modelMapper.map(p, RequestClienteDTO.class));
    }

    public RequestClienteDTO obterPorId(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException());

        return modelMapper.map(cliente, RequestClienteDTO.class);
    }

    public RequestClienteDTO criarCliente(RequestClienteDTO dto) {
        Cliente cliente = modelMapper.map(dto, Cliente.class);
        clienteRepository.save(cliente);

        return modelMapper.map(cliente, RequestClienteDTO.class);
    }

      public RequestClienteDTO atualizarCliente(Long id, RequestClienteDTO dto) {
        Cliente cliente = modelMapper.map(dto, Cliente.class);
        cliente.setId(id);
        cliente = clienteRepository.save(cliente);
        return modelMapper.map(cliente, RequestClienteDTO.class);
    }

    public void excluirCliente(Long id) {
        clienteRepository.deleteById(id);
    }
}
