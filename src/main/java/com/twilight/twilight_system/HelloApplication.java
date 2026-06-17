package com.twilight.twilight_system;

import com.twilight.twilight_system.util.LoggerUtil;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;


public class HelloApplication extends Application { //Herdo de Aplication, porque é o que me dá permissão pra criar janelas.


    static Stage stage;

    /**
     * Gerencia a troca de telas do sistema de forma centralizada.
     */
    public static void mudarTela(String fxmlNome) { // Lógica flexível: aceita o padrão "-view.fxml" ou nomes customizados
        try {
            String path;
            if (fxmlNome.equals("auditoria")) {
                path = "/com/twilight/twilight_system/auditoria-view.fxml";
            } else {
                path = "/com/twilight/twilight_system/" + fxmlNome + "-view.fxml";
            }

            System.out.println("DEBUG: Tentando carregar: " + path); //Console, pra acompanhar o que o Sistema tá fazendo

            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource(path)); //Instanciar

            if (loader.getLocation() == null) {
                System.err.println("ERRO: Arquivo não encontrado no caminho: " + path);
                return;
            }

            Scene cena = new Scene(loader.load());
            stage.setScene(cena);
            stage.show();

        }  catch (IOException e) {
        // O requisito pede: a) Ação, b) Usuário, c) Data/Hora, d) Descrição do erro
        // O LoggerUtil.registrarErro já trata a Data/Hora internamente.

        LoggerUtil.registrarErro(
                "SISTEMA",                      // b) Usuário executor
                "ERRO_CARREGAR_TELA: " + fxmlNome, // a) Ação executada
                e.getMessage()                  // d) Descrição da exceção
        );

        e.printStackTrace();
    }
    }

    @Override
    public void start(Stage primaryStage) {
        stage = primaryStage;
        stage.setTitle("Twilight System");
        // Tela inicial do sistema
        mudarTela("login");
    }

    public static void main(String[] args) {
        launch();
    }
}