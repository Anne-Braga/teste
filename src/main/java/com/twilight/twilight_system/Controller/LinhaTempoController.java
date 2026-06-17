package com.twilight.twilight_system.Controller;

import com.twilight.twilight_system.HelloApplication;
import com.twilight.twilight_system.Model.LinhaDoTempo;
import com.twilight.twilight_system.DAO.LinhaDoTempoDAO;
import com.twilight.twilight_system.util.LoggerUtil; // Import necessário para o log
import com.twilight.twilight_system.util.Session;   // Import necessário para o log
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.beans.property.SimpleStringProperty;

public class LinhaTempoController {

    @FXML private TextField txtCidade;
    @FXML private TextField txtAnoChegada;
    @FXML private TableView<LinhaDoTempo> tabelaTempo;

    @FXML private TableColumn<LinhaDoTempo, String> colCidade;
    @FXML private TableColumn<LinhaDoTempo, Number> colAno;
    @FXML private TableColumn<LinhaDoTempo, String> colPermanencia;
    @FXML private TableColumn<LinhaDoTempo, String> colRisco;

    private final LinhaDoTempoDAO dao = new LinhaDoTempoDAO();

    @FXML
    public void initialize() {
        colCidade.setCellValueFactory(data -> data.getValue().cidadeProperty());
        colAno.setCellValueFactory(data -> data.getValue().anoChegadaProperty());
        colPermanencia.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getTempo()));
        colRisco.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getRisco()));
        carregarTabela();
    }

    @FXML
    protected void onRegistrarClick() {
        String cidade = txtCidade.getText();
        String textoAno = txtAnoChegada.getText();

        if (cidade.isEmpty() || textoAno.isEmpty()) {
            exibirAlerta("Erro", "Preencha todos os campos.");
            return;
        }

        try {
            int ano = Integer.parseInt(textoAno);
            LinhaDoTempo novoRegistro = new LinhaDoTempo(cidade, ano);

            // Tenta salvar no banco
            dao.salvar(novoRegistro);

            // RASTREABILIDADE (RF 5): Registra o sucesso no log
            LoggerUtil.registrarAcao(Session.emailLogado, "Cadastrou cidade na linha do tempo: " + cidade);

            txtCidade.clear();
            txtAnoChegada.clear();
            carregarTabela();

        } catch (NumberFormatException e) {
            exibirAlerta("Erro", "O ano deve ser um número.");
        } catch (Exception e) {
            // LOG DE EXCEÇÕES (RF 6): Registra falhas técnicas no log
            LoggerUtil.registrarAcao(Session.emailLogado, "ERRO AO SALVAR NO BANCO: " + e.getMessage());
            exibirAlerta("Erro", "Ocorreu um erro ao salvar no banco de dados.");
        }
    }

    private void carregarTabela() {
        try {
            ObservableList<LinhaDoTempo> lista = FXCollections.observableArrayList(dao.listarTodos());
            tabelaTempo.setItems(lista);
        } catch (Exception e) {
            LoggerUtil.registrarAcao(Session.emailLogado, "ERRO AO CARREGAR TABELA: " + e.getMessage());
        }
    }

    @FXML
    protected void onVoltarMenuClick() {
        HelloApplication.mudarTela("menu");
    }

    private void exibirAlerta(String titulo, String msg) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Twilight System");
        alerta.setHeaderText(titulo);
        alerta.setContentText(msg);
        alerta.show();
    }
}