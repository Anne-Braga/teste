package com.twilight.twilight_system.Model;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Livro {
    private Integer id;
    private final StringProperty titulo = new SimpleStringProperty(this, "titulo");
    private final StringProperty autor = new SimpleStringProperty(this, "autor");
    private final StringProperty genero = new SimpleStringProperty(this, "genero");

    public Livro() {}

    public Livro(String titulo, String autor, String genero) {
        setTitulo(titulo);
        setAutor(autor);
        setGenero(genero);
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    // Métodos do Título (Padrão JavaFX Property)
    public String getTitulo() {
        return titulo.get();
    }

    public void setTitulo(String value) {
        titulo.set(value);
    }

    public StringProperty tituloProperty() {
        return titulo;
    }

    // Métodos do Autor
    public String getAutor() {
        return autor.get();
    }

    public void setAutor(String value) {
        autor.set(value);
    }

    public StringProperty autorProperty() {
        return autor;
    }

    // Métodos do Gênero
    public String getGenero() {
        return genero.get();
    }

    public void setGenero(String value) {
        genero.set(value);
    }

    public StringProperty generoProperty() {
        return genero;
    }
}