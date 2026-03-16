package com.kaio.contato;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication
@RestController
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @PostMapping("/contato")
    public String criarContato() {
        return "Contato criado com sucesso!";
    }

    @GetMapping("/contato")
    public String listarContato() {
        return "Lista de contatos!";
    }

    @PutMapping("/contato")
    public String atualizarContato() {
        return "Contato atualizado!";
    }

    @DeleteMapping("/contato")
    public String deletarContato() {
        return "Contato deletado!";
    }
}