package com.twilight.twilight_system.Model;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class LogEntry {
    private final StringProperty dataHora = new SimpleStringProperty();
    private final StringProperty usuario = new SimpleStringProperty();
    private final StringProperty acao = new SimpleStringProperty();

    public LogEntry(String dataHora, String usuario, String acao) {
        this.dataHora.set(dataHora);
        this.usuario.set(usuario);
        this.acao.set(acao);
    }

    public StringProperty dataHoraProperty() { return dataHora; }
    public StringProperty usuarioProperty() { return usuario; }
    public StringProperty acaoProperty() { return acao; }
}