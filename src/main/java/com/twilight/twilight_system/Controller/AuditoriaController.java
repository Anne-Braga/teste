package com.twilight.twilight_system.Controller;

import com.twilight.twilight_system.HelloApplication;
import com.twilight.twilight_system.Model.LogEntry;
import com.twilight.twilight_system.util.LoggerUtil;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class AuditoriaController {

    @FXML
    private TableView<LogEntry> tabelaLogs;

    @FXML
    private TableColumn<LogEntry, String> colData;

    @FXML
    private TableColumn<LogEntry, String> colUsuario;

    @FXML
    private TableColumn<LogEntry, String> colAcao;

    /**
     * O metodo initialize é chamado automaticamente pelo JavaFX
     * logo após o carregamento do arquivo FXML.
     */
    @FXML
    public void initialize() {
        // Vincula as colunas da tabela às propriedades do objeto LogEntry
        colData.setCellValueFactory(data -> data.getValue().dataHoraProperty());
        colUsuario.setCellValueFactory(data -> data.getValue().usuarioProperty());
        colAcao.setCellValueFactory(data -> data.getValue().acaoProperty());

        // Carrega os logs do LoggerUtil e converte para uma lista observável que a TableView entende
        tabelaLogs.setItems(FXCollections.observableArrayList(LoggerUtil.lerLogs()));
    }

    @FXML
    protected void onVoltarMenuClick() {
        // Retorna para a tela de menu
        HelloApplication.mudarTela("menu");
    }
}