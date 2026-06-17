package com.twilight.twilight_system.Controller;

import com.twilight.twilight_system.HelloApplication;
import com.twilight.twilight_system.DAO.UsuarioDAO; // Importação necessária
import com.twilight.twilight_system.util.LoggerUtil;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class CadastroController {

    @FXML private TextField txtNome;
    @FXML private TextField txtEmailCadastro;
    @FXML private PasswordField txtSenhaCadastro;

    @FXML
    protected void onSalvarCadastroClick() {
        String nome = txtNome.getText().trim();
        String email = txtEmailCadastro.getText().trim();
        String senha = txtSenhaCadastro.getText().trim();

        // Vou validar o e-mail
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

        if (nome.isEmpty() || email.isEmpty() || senha.isEmpty()) {
            exibirAlerta("Erro", "Por favor, preencha todos os dados!");
            return;
        }

        if (!email.matches(emailRegex)) {
            exibirAlerta("Erro", "Formato de e-mail inválido.");
            return;
        }

        //  Persistência (Chamo o DAO)
        try {
            new UsuarioDAO().salvar(nome, email, senha);

            // 3. Rastreabilidade (RF 5)
            LoggerUtil.registrarAcao(email, "USUARIO_CRIADO_SUCESSO");

            exibirAlerta("Sucesso", "Cadastro concluído com sucesso!");
            HelloApplication.mudarTela("login");

        } catch (Exception e) {
            LoggerUtil.registrarAcao(email, "ERRO_CADASTRO: " + e.getMessage());
            exibirAlerta("Erro", "Falha ao salvar usuário: " + e.getMessage());
        }
    }

    @FXML //Botão de voltar
    protected void onIrParaLoginClick() {
        HelloApplication.mudarTela("login");
    }

    private void exibirAlerta(String titulo, String mensagem) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Twilight System");
        alerta.setHeaderText(titulo);
        alerta.setContentText(mensagem);
        alerta.show();
    }
}