package com.controle.controlegastosbackend.model;

import jakarta.persistence.*;

@Entity
public class Gasto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String categoria;
    private double valor;
    private String parcela;

    public Gasto() { }

    public Gasto(String nome, String categoria, double valor, String parcela) {
        this.nome = nome;
        this.categoria = categoria;
        this.valor = valor;
        this.parcela = parcela;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }
    public String getParcela() { return parcela; }
    public void setParcela(String parcela) { this.parcela = parcela; }
}