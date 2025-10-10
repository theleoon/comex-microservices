package br.com.alura.comex.controller;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.alura.comex.model.LoginEventDTO;
import br.com.alura.comex.model.RequestTokenDTO;
import br.com.alura.comex.model.Usuario;
import br.com.alura.comex.model.ValidateTokenDTO;
import br.com.alura.comex.repository.UsuarioRepository;
import br.com.alura.comex.security.DadosTokenJWT;
import br.com.alura.comex.service.TokenService;
import br.com.alura.comex.service.UsuarioService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/login")
public class AuthController {

    @Autowired
    private AuthenticationManager manager;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private UsuarioService usuarioService;

    
    @Autowired
    private RabbitTemplate rabbitTemplate;

    private final String ROUTING_KEY = "comex.login";

    @PostMapping
    public ResponseEntity<Object> efetuarLogin(@RequestBody @Valid RequestAutenticacao dados) {
        var authenticationToken = new UsernamePasswordAuthenticationToken(dados.login(), dados.senha());
        var authentication = manager.authenticate(authenticationToken);
        var tokenJWT = tokenService.gerarToken((Usuario) authentication.getPrincipal());

        if(authentication.isAuthenticated()){
                // Envia mensagem na fila do RabbitMQ
                var loginEvent = new LoginEventDTO(tokenJWT, dados.login(), true, "AUTH");
                rabbitTemplate.convertAndSend(ROUTING_KEY, loginEvent.toString());
        } else {
                var loginEvent = new LoginEventDTO(tokenJWT, dados.login(), true, "BLOCK");
                rabbitTemplate.convertAndSend(ROUTING_KEY, loginEvent.toString());
        }       

        return ResponseEntity.ok(new DadosTokenJWT(tokenJWT));
    }

    @PostMapping("/init")
    public HttpStatus inicializaNovoUsuario() {

        String login = "admin@comex.com";
        String senha = "12345678";
        usuarioService.save(login, senha);

        return HttpStatus.CREATED;
    }

    @PostMapping("/validate")
    public ResponseEntity<ValidateTokenDTO> validar(@RequestBody RequestTokenDTO dto) {
        boolean isValid = false;

        try {

            String subject = tokenService.getSubject(dto.token());
            if (subject != null) {
                isValid = usuarioRepository.existsByEmail(subject);
            }
        } catch (Exception e) {

           System.out.println("Tentativa de validação de token falhou: "); 
           System.out.println(e.getMessage());
        }

        // Retorna a resposta final com o status 200 OK e o JSON {"valid": true/false}
        return ResponseEntity.ok(new ValidateTokenDTO(isValid));
    }

}
