package com.example.jogodoimpostor.model;

public class Palavra {
    private int id;
    private String palavra;
    private String categoria;

    public Palavra(int id, String palavra, String categoria) {
        this.id = id;
        this.palavra = palavra;
        this.categoria = categoria;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getPalavra() {
        return palavra;
    }

    public void setPalavra(String palavra) {
        this.palavra = palavra;
    }
}
