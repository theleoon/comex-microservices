package br.com.alura.comex.amqp;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import br.com.alura.comex.model.Login;
import br.com.alura.comex.model.LoginEventDTO;
import br.com.alura.comex.repository.LoginRepository;

@Component
public class LoginListener {

    @Autowired
    LoginRepository loginRepository;

    @RabbitListener(queues = "comex.login")
    public void recebeMensagem(LoginEventDTO message){

        Login login = new Login(null, message.token(), message.email(), message.status(), message.tipo());
        loginRepository.save(login);

        System.out.println(message.toString());
    }

}
