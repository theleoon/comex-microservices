package br.com.alura.comex.http;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@FeignClient("usuario-ms")
public interface UsuarioClient {
    @RequestMapping(method = RequestMethod.GET, value = "/login/verificar-token")
    boolean tokenValido();

}