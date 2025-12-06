package br.com.cinema.model;

public class Sala {
    private Integer idSala;
    private String nomeSala;
    private Integer capacidade;
    private String tipo;

    public Sala() {
    }

    public Sala(Integer idSala, String nomeSala, Integer capacidade, String tipo) {
        this.idSala = idSala;
        this.nomeSala = nomeSala;
        this.capacidade = capacidade;
        this.tipo = tipo;
    }

    public Integer getIdSala() {
        return idSala;
    }

    public void setIdSala(Integer idSala) {
        this.idSala = idSala;
    }

    public String getNomeSala() {
        return nomeSala;
    }

    public void setNomeSala(String nomeSala) {
        this.nomeSala = nomeSala;
    }

    public Integer getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(Integer capacidade) {
        this.capacidade = capacidade;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}

