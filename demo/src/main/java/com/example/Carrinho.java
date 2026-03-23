package com.example;

public class Carrinho {

    private Carrinho() {}
    private static Carrinho instance = new Carrinho();

    public static Carrinho getInstance() {
        return instance;
    }

    private int quantidadeItens;
    private double valorTotal;

    public int getQuantidadeItens() {
        return quantidadeItens;
    }

    public void setQuantidadeItens(int quantidadeItens) {
        this.quantidadeItens = quantidadeItens;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }
}