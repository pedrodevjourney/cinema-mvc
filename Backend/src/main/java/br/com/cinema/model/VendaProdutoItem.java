package br.com.cinema.model;

import java.math.BigDecimal;

public class VendaProdutoItem {
    private Integer idItem;
    private Integer idVenda;
    private Integer idProduto;
    private Integer quantidade;
    private BigDecimal valorUnitario;

    public VendaProdutoItem() {
    }

    public VendaProdutoItem(Integer idItem, Integer idVenda, Integer idProduto, Integer quantidade, BigDecimal valorUnitario) {
        this.idItem = idItem;
        this.idVenda = idVenda;
        this.idProduto = idProduto;
        this.quantidade = quantidade;
        this.valorUnitario = valorUnitario;
    }

    public Integer getIdItem() {
        return idItem;
    }

    public void setIdItem(Integer idItem) {
        this.idItem = idItem;
    }

    public Integer getIdVenda() {
        return idVenda;
    }

    public void setIdVenda(Integer idVenda) {
        this.idVenda = idVenda;
    }

    public Integer getIdProduto() {
        return idProduto;
    }

    public void setIdProduto(Integer idProduto) {
        this.idProduto = idProduto;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public BigDecimal getValorUnitario() {
        return valorUnitario;
    }

    public void setValorUnitario(BigDecimal valorUnitario) {
        this.valorUnitario = valorUnitario;
    }
}

