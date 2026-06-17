package com.twilight.twilight_system.Model;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.property.IntegerProperty;
import java.time.LocalDate;

public class LinhaDoTempo {
    private Integer id;
    private final StringProperty cidade = new SimpleStringProperty(this, "cidade");
    private final IntegerProperty anoChegada = new SimpleIntegerProperty(this, "anoChegada");

    public LinhaDoTempo() {}

    public LinhaDoTempo(String cidade, int anoChegada) {
        setCidade(cidade);
        setAnoChegada(anoChegada);
    }

    // --- ID ---
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    // --- Cidade ---
    public String getCidade() { return cidade.get(); }
    public void setCidade(String value) { cidade.set(value); }
    public StringProperty cidadeProperty() { return cidade; }

    // --- Ano de Chegada ---
    public int getAnoChegada() { return anoChegada.get(); }
    public void setAnoChegada(int value) { anoChegada.set(value); }
    public IntegerProperty anoChegadaProperty() { return anoChegada; }

    // --- MÉTODOS DE CÁLCULO (Para a Tabela) ---

    public String getTempo() {
        int anoAtual = LocalDate.now().getYear();
        return String.valueOf(anoAtual - getAnoChegada());
    }

    public String getRisco() {
        int anoAtual = LocalDate.now().getYear();
        int tempo = anoAtual - getAnoChegada();
        // A regra que você definiu: 6 anos ou mais = Risco Alto
        return (tempo >= 6) ? "ALTO" : "Baixo";
    }
}