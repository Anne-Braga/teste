package com.twilight.twilight_system.Controller;

import com.twilight.twilight_system.HelloApplication;
import com.twilight.twilight_system.Model.Livro;
import com.twilight.twilight_system.DAO.LivroDAO;
import com.twilight.twilight_system.util.LoggerUtil; // Import necessário
import com.twilight.twilight_system.util.Session;   // Import necessário
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class LivrosController {

    @FXML private TextField txtTitulo;
    @FXML private TextField txtAutor;
    @FXML private ComboBox<String> cbGenero;
    @FXML private TableView<Livro> tabelaLivros;
    @FXML private TableColumn<Livro, String> colTitulo;
    @FXML private TableColumn<Livro, String> colAutor;
    @FXML private TableColumn<Livro, String> colGenero;

    @FXML
    public void initialize() {
        colTitulo.setCellValueFactory(cellData -> cellData.getValue().tituloProperty());
        colAutor.setCellValueFactory(cellData -> cellData.getValue().autorProperty());
        colGenero.setCellValueFactory(cellData -> cellData.getValue().generoProperty());

        cbGenero.getItems().addAll("Romance", "Fantasia", "Mistério", "Terror", "Ficção", "Ação");

        carregarTabela();
    }

    @FXML
    public void onSalvarLivroClick() {
        if (txtTitulo.getText().isEmpty() || cbGenero.getValue() == null) {
            mostrarAlerta("Atenção", "Preencha os campos obrigatórios (Título e Gênero).");
            return;
        }

        try {
            Livro novoLivro = new Livro(txtTitulo.getText(), txtAutor.getText(), cbGenero.getValue());
            new LivroDAO().salvar(novoLivro);

            // RASTREABILIDADE (RF 5)
            LoggerUtil.registrarAcao(Session.emailLogado, "Cadastrou o livro: " + txtTitulo.getText());

            txtTitulo.clear();
            txtAutor.clear();
            cbGenero.setValue(null);
            carregarTabela();
        } catch (Exception e) {
            // LOG DE EXCEÇÕES (RF 6)
            LoggerUtil.registrarAcao(Session.emailLogado, "ERRO AO SALVAR LIVRO: " + e.getMessage());
            mostrarAlerta("Erro", "Não foi possível salvar o livro.");
        }
    }

    @FXML
    public void onRemoverLivroClick() {
        Livro selecionado = tabelaLivros.getSelectionModel().getSelectedItem();
        if (selecionado != null) {
            try {
                new LivroDAO().remover(selecionado.getId());

                // RASTREABILIDADE (RF 5)
                LoggerUtil.registrarAcao(Session.emailLogado, "Removeu o livro: " + selecionado.getTitulo());

                carregarTabela();
            } catch (Exception e) {
                // LOG DE EXCEÇÕES (RF 6)
                LoggerUtil.registrarAcao(Session.emailLogado, "ERRO AO REMOVER LIVRO: " + e.getMessage());
                mostrarAlerta("Erro", "Não foi possível remover o livro.");
            }
        } else {
            mostrarAlerta("Seleção", "Por favor, selecione um livro na tabela para remover.");
        }
    }

    @FXML
    public void onVoltarMenuClick() {
        HelloApplication.mudarTela("menu");
    }

    private void carregarTabela() {
        try {
            LivroDAO dao = new LivroDAO();
            ObservableList<Livro> observableList = FXCollections.observableArrayList(dao.listarTodos());
            tabelaLivros.setItems(observableList);
        } catch (Exception e) {
            LoggerUtil.registrarAcao(Session.emailLogado, "ERRO AO CARREGAR TABELA DE LIVROS: " + e.getMessage());
        }
    }

    private void mostrarAlerta(String titulo, String mensagem) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensagem);
        alerta.showAndWait();
    }
}