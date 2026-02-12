package dev.flavio.desafio_full_stack_senior.presentation.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class HomeController {
    @GetMapping
    public String home(){
        return "Desafio Técnico – Desenvolvedor(a) Sênior Full Stack";
    }
}
