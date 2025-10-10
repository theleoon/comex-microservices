package br.com.alura.comex.service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import br.com.alura.comex.model.Usuario;
import br.com.alura.comex.model.UsuarioDTO;
import br.com.alura.comex.repository.UsuarioRepository;
import jakarta.persistence.EntityNotFoundException;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder encoder;

    public void save(String email, String senha) {
        usuarioRepository.save(new Usuario(email, encoder.encode(senha)));
    }

    @Autowired
    ModelMapper modelMapper;

    public Page<UsuarioDTO> obterTodos(Pageable paginacao) {
        return usuarioRepository
                .findAll(paginacao)
                .map(p -> modelMapper.map(p, UsuarioDTO.class));
    }

    public UsuarioDTO obterPorId(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException());

        return modelMapper.map(usuario, UsuarioDTO.class);
    }

    public UsuarioDTO criarCliente(UsuarioDTO dto) {
        Usuario usuario = modelMapper.map(dto, Usuario.class);
        usuarioRepository.save(usuario);

        return modelMapper.map(usuario, UsuarioDTO.class);
    }

      public UsuarioDTO atualizarCliente(Long id, UsuarioDTO dto) {
        Usuario usuario = modelMapper.map(dto, Usuario.class);
        usuario.setId(id);
        usuario = usuarioRepository.save(usuario);
        return modelMapper.map(usuario, UsuarioDTO.class);
    }

    public void excluir(Long id) {
        usuarioRepository.deleteById(id);
    }

}