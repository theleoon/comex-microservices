package br.com.alura.comex.security;

import java.io.IOException;
import java.util.Collections;

import org.springframework.http.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.filter.OncePerRequestFilter;

import br.com.alura.comex.model.RequestTokenDTO;
import br.com.alura.comex.model.ValidateTokenDTO;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class SecurityFilter extends OncePerRequestFilter {

    private final RestClient restClient;

    public SecurityFilter(RestClient.Builder restClientBuilder) {
        this.restClient = restClientBuilder.build();
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        var tokenJWT = recuperarToken(request);
               
        if (tokenJWT != null) {
            try {
                
                var requestDto = new RequestTokenDTO(tokenJWT);

                var responseDto = restClient.post()
                        .uri("http://UsuarioAPI/login/validate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(requestDto)
                        .retrieve() 
                        .body(ValidateTokenDTO.class); 

                if (responseDto != null && responseDto.valid()) {
                    var authentication = new UsernamePasswordAuthenticationToken(null, null, Collections.emptyList());

                    SecurityContextHolder.getContext().setAuthentication(authentication);
                }
            } catch (RestClientException e) {
                System.out.println("Erro ao validar o token:");
                System.out.println(e.getMessage());
            }

        }

        filterChain.doFilter(request, response);
    }

    private String recuperarToken(HttpServletRequest request) {
        var authorizationHeader = request.getHeader("Authorization");
        if (authorizationHeader != null) {
            return authorizationHeader.replace("Bearer ", "");
        }

        return null;
    }
}
