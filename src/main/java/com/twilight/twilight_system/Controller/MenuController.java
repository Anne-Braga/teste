package com.twilight.twilight_system.Controller;

import com.twilight.twilight_system.HelloApplication;
import com.twilight.twilight_system.util.Session;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class MenuController {


    @FXML private Button btnAuditoria;

    @FXML // Metodo Esconde o botão se não for o admin
    public void initialize() {
        if (!"admin@twilight.com".equals(Session.emailLogado)) {
            btnAuditoria.setVisible(false);
            btnAuditoria.setManaged(false); // Remove o espaço ocupado pelo botão
        }
    }

    // ------Meus métodos-------
    @FXML
    protected void onIrParaLinhaTempoClick() {
        HelloApplication.mudarTela("linha-tempo");
    }

    @FXML
    protected void onIrParaLivrosClick() {
        HelloApplication.mudarTela("livros");
    }

    @FXML
    protected void onSairClick() {
        HelloApplication.mudarTela("login");
    }

    // --- Auditoria-------
    @FXML
    protected void onIrParaAuditoriaClick() {
        HelloApplication.mudarTela("auditoria");
    }
}