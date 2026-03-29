package com.atividadePi.springboot.service;

import com.atividadePi.springboot.model.Personagem;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class PersonagemService {

    private final String URL = "https://hp-api.onrender.com/api/characters";

    public List<Personagem> buscarPersonagens() {

        RestTemplate restTemplate = new RestTemplate();

        return restTemplate.exchange(
                URL,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<Personagem>>() {}
        ).getBody();
    }
}