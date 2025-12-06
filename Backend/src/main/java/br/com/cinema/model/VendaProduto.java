package br.com.cinema.model;

import java.time.LocalDateTime;
import java.math.BigDecimal;

public class VendaProduto {
    private Integer idVenda;
    private LocalDateTime dataVenda;
    private BigDecimal valorTotal;

    public VendaProduto() {
    }

    public VendaProduto(Integer idVenda, LocalDateTime dataVenda, BigDecimal valorTotal) {
        this.idVenda = idVenda;
        this.dataVenda = dataVenda;
        this.valorTotal = valorTotal;
    }

    public Integer getIdVenda() {
        return idVenda;
    }

    public void setIdVenda(Integer idVenda) {
        this.idVenda = idVenda;
    }

    public LocalDateTime getDataVenda() {
        return dataVenda;
    }

    public void setDataVenda(LocalDateTime dataVenda) {
        this.dataVenda = dataVenda;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(BigDecimal valorTotal) {
        this.valorTotal = valorTotal;
    }
}

