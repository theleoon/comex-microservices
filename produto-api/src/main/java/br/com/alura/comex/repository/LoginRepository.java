package br.com.alura.comex.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.alura.comex.model.Login;

public interface LoginRepository extends JpaRepository<Login, Long>{

}
