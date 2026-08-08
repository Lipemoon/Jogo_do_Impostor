package com.example.jogodoimpostor.model;

public class PalavraInfiltrado {

    private int id;
    private String palavraCivil;
    private String palavraInfiltrado;

    public PalavraInfiltrado(int id, String palavraCivil, String palavraInfiltrado) {
        this.id = id;
        this.palavraCivil = palavraCivil;
        this.palavraInfiltrado = palavraInfiltrado;
    }

    public int getId() {
        return id;
    }

    public String getPalavraCivil() {
        return palavraCivil;
    }

    public String getPalavraInfiltrado() {
        return palavraInfiltrado;
    }
}
