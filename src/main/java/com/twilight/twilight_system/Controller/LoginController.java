package com.twilight.twilight_system.Controller;

import com.twilight.twilight_system.HelloApplication;
import com.twilight.twilight_system.DAO.UsuarioDAO;
import com.twilight.twilight_system.util.LoggerUtil;
import com.twilight.twilight_system.util.Session;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;      //Essas são as importações
import javafx.scene.control.TextField;         // vão aparecendo automaticamente

public class LoginController {

    @FXML
    private TextField txtEmail;      //TextField - padrão pra entrada de texto
    @FXML
    private PasswordField txtSenha; //PasswordField - mesma coisa só que pontinhos, dados sensíveis
    //São minha ponte entre a interface(front) e o código (back).

    @FXML
    protected void onLoginClick() { //Quando eu clicar

        String email = txtEmail.getText().trim(); //trim - higienização
        String senha = txtSenha.getText();
        //Essa parte vai até o meu componente visual e extrai o que o usuário digitou nele

        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"; //Aqui fiz a expressão regular, pra validação de dados

        if (email.isEmpty() || !email.matches(emailRegex)) {
            exibirAlerta("Erro de Validação", "Insira um e-mail válido.");
            return;
        }

        if (senha.isEmpty()) {
            exibirAlerta("Erro de Validação", "A senha não pode estar vazia.");
            return;
        } //Parte de validação de e-mail e senha e chamando o metodo exibirAlerta


        //Aqui eu tento fazer a comunicação com a camada de persistência DAO
        try {
            UsuarioDAO usuarioDAO = new UsuarioDAO(); //instaciação
            boolean usuarioValido = usuarioDAO.autenticar(email, senha);

            if (usuarioValido) { // se retornou TRUE
                Session.emailLogado = email;
                LoggerUtil.registrarAcao(email, "LOGIN_SUCESSO");
                HelloApplication.mudarTela("menu");
            } else {
                // 4. Auditoria de Falha (RF 6)
                LoggerUtil.registrarAcao(email, "LOGIN_FALHA: Credenciais incorretas");
                exibirAlerta("Erro de Login", "E-mail ou senha incorretos!");
            }
        } catch (Exception e) {
            // 5. Log de Exceções Técnicas (RF 6)
            LoggerUtil.registrarAcao(email, "ERRO_SISTEMA_LOGIN: " + e.getMessage());
            exibirAlerta("Erro Técnico", "Falha na comunicação com o banco de dados.");
        }
    }

    @FXML
    protected void onIrParaCadastroClick() { //o que acontece quando eu clico aqui no btn de cadastrar

        HelloApplication.mudarTela("cadastro");
    }

    private void exibirAlerta(String titulo, String mensagem) {
        Alert alerta = new Alert(Alert.AlertType.ERROR); //Instanciei
        alerta.setTitle("Twilight System");
        alerta.setHeaderText(titulo);
        alerta.setContentText(mensagem);
        alerta.show();
    } //Metodo das janelinhas
}