package com.atividadePi.springboot.controller;

import com.atividadePi.springboot.model.Personagem;
import com.atividadePi.springboot.service.PersonagemService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/personagens")
public class PersonagemController {

    private final PersonagemService personagemService;

    public PersonagemController(PersonagemService personagemService) {
        this.personagemService = personagemService;
    }

    @GetMapping
    public List<Personagem> listarPersonagens() {
        return personagemService.buscarPersonagens();
    }
    @GetMapping("/{nome}")
    public Personagem buscarPorNome(@PathVariable String nome) {

    List<Personagem> personagens = personagemService.buscarPersonagens();

    for (Personagem personagem : personagens) {
        if (personagem.getNome().equalsIgnoreCase(nome)) {
            return personagem;
        }
    }

    return null;
}
}