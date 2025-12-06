package br.com.cinema.model;

import java.time.LocalDateTime;
import java.math.BigDecimal;

public class Ingresso {
    private Integer idIngresso;
    private Integer idSessao;
    private String assento;
    private BigDecimal valorPago;
    private LocalDateTime dataVenda;

    public Ingresso() {
    }

    public Ingresso(Integer idIngresso, Integer idSessao, String assento, BigDecimal valorPago, LocalDateTime dataVenda) {
        this.idIngresso = idIngresso;
        this.idSessao = idSessao;
        this.assento = assento;
        this.valorPago = valorPago;
        this.dataVenda = dataVenda;
    }

    public Integer getIdIngresso() {
        return idIngresso;
    }

    public void setIdIngresso(Integer idIngresso) {
        this.idIngresso = idIngresso;
    }

    public Integer getIdSessao() {
        return idSessao;
    }

    public void setIdSessao(Integer idSessao) {
        this.idSessao = idSessao;
    }

    public String getAssento() {
        return assento;
    }

    public void setAssento(String assento) {
        this.assento = assento;
    }

    public BigDecimal getValorPago() {
        return valorPago;
    }

    public void setValorPago(BigDecimal valorPago) {
        this.valorPago = valorPago;
    }

    public LocalDateTime getDataVenda() {
        return dataVenda;
    }

    public void setDataVenda(LocalDateTime dataVenda) {
        this.dataVenda = dataVenda;
    }
}

