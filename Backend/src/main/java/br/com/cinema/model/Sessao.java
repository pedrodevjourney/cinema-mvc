package br.com.cinema.model;

import java.time.LocalDateTime;
import java.math.BigDecimal;

public class Sessao {
    private Integer idSessao;
    private Integer idFilme;
    private Integer idSala;
    private LocalDateTime horario;
    private BigDecimal valorIngresso;

    public Sessao() {
    }

    public Sessao(Integer idSessao, Integer idFilme, Integer idSala, LocalDateTime horario, BigDecimal valorIngresso) {
        this.idSessao = idSessao;
        this.idFilme = idFilme;
        this.idSala = idSala;
        this.horario = horario;
        this.valorIngresso = valorIngresso;
    }

    public Integer getIdSessao() {
        return idSessao;
    }

    public void setIdSessao(Integer idSessao) {
        this.idSessao = idSessao;
    }

    public Integer getIdFilme() {
        return idFilme;
    }

    public void setIdFilme(Integer idFilme) {
        this.idFilme = idFilme;
    }

    public Integer getIdSala() {
        return idSala;
    }

    public void setIdSala(Integer idSala) {
        this.idSala = idSala;
    }

    public LocalDateTime getHorario() {
        return horario;
    }

    public void setHorario(LocalDateTime horario) {
        this.horario = horario;
    }

    public BigDecimal getValorIngresso() {
        return valorIngresso;
    }

    public void setValorIngresso(BigDecimal valorIngresso) {
        this.valorIngresso = valorIngresso;
    }
}

