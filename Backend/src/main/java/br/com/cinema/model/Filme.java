package br.com.cinema.model;

import java.time.LocalDate;

public class Filme {
    private Integer idFilme;
    private String titulo;
    private String genero;
    private Integer duracaoMin;
    private String classificacao;
    private String sinopse;
    private LocalDate dataEstreia;

    public Filme() {
    }

    public Filme(Integer idFilme, String titulo, String genero, Integer duracaoMin, String classificacao, String sinopse, LocalDate dataEstreia) {
        this.idFilme = idFilme;
        this.titulo = titulo;
        this.genero = genero;
        this.duracaoMin = duracaoMin;
        this.classificacao = classificacao;
        this.sinopse = sinopse;
        this.dataEstreia = dataEstreia;
    }

    public Integer getIdFilme() {
        return idFilme;
    }

    public void setIdFilme(Integer idFilme) {
        this.idFilme = idFilme;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public Integer getDuracaoMin() {
        return duracaoMin;
    }

    public void setDuracaoMin(Integer duracaoMin) {
        this.duracaoMin = duracaoMin;
    }

    public String getClassificacao() {
        return classificacao;
    }

    public void setClassificacao(String classificacao) {
        this.classificacao = classificacao;
    }

    public String getSinopse() {
        return sinopse;
    }

    public void setSinopse(String sinopse) {
        this.sinopse = sinopse;
    }

    public LocalDate getDataEstreia() {
        return dataEstreia;
    }

    public void setDataEstreia(LocalDate dataEstreia) {
        this.dataEstreia = dataEstreia;
    }
}

