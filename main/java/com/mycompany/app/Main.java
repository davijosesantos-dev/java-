package com.mycompany.app;

public class Main {
    public static void main(String[] args) {
        Autor autor = new Autor("Jess", "Brasileira");

        autor.setEstrategiaPublicacao(new EstrategiaPublicacaoLivro());
        autor.publicar();

        autor.setEstrategiaPublicacao(new EstrategiaPublicacaoArtigo());
        autor.publicar();
    }
}