package br.com.fatec.at1_ci_inicial.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class NomeController {

    @GetMapping("nome")
    public String hello() {
        return "Yasmin Pires";
    }

}