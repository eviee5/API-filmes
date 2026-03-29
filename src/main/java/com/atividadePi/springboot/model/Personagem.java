package com.atividadePi.springboot.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Personagem {

    @JsonProperty("name")
    private String nome;

    @JsonProperty("species")
    private String especie;

    @JsonProperty("gender")
    private String genero;

    @JsonProperty("house")
    private String casa;

    @JsonProperty("dateOfBirth")
    private String dataNascimento;

    @JsonProperty("wizard")
    private boolean bruxo;

    @JsonProperty("actor")
    private String ator;

    public Personagem() {
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getCasa() {
        return casa;
    }

    public void setCasa(String casa) {
        this.casa = casa;
    }

    public String getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(String dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public boolean isBruxo() {
        return bruxo;
    }

    public void setBruxo(boolean bruxo) {
        this.bruxo = bruxo;
    }

    public String getAtor() {
        return ator;
    }

    public void setAtor(String ator) {
        this.ator = ator;
    }
}