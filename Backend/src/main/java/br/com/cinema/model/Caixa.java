package br.com.cinema.model;

import java.time.LocalDateTime;
import java.math.BigDecimal;

public class Caixa {
    private Integer idMov;
    private String tipo;
    private String descricao;
    private BigDecimal valor;
    private LocalDateTime dataMov;
    private String origem;

    public Caixa() {
    }

    public Caixa(Integer idMov, String tipo, String descricao, BigDecimal valor, LocalDateTime dataMov, String origem) {
        this.idMov = idMov;
        this.tipo = tipo;
        this.descricao = descricao;
        this.valor = valor;
        this.dataMov = dataMov;
        this.origem = origem;
    }

    public Integer getIdMov() {
        return idMov;
    }

    public void setIdMov(Integer idMov) {
        this.idMov = idMov;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public LocalDateTime getDataMov() {
        return dataMov;
    }

    public void setDataMov(LocalDateTime dataMov) {
        this.dataMov = dataMov;
    }

    public String getOrigem() {
        return origem;
    }

    public void setOrigem(String origem) {
        this.origem = origem;
    }
}

