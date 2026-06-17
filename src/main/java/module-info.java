module twilight.system {

    requires javafx.controls;
    requires javafx.fxml;

    // Isso permite que o JavaFX encontre suas classes de visualização
    opens com.twilight.twilight_system to javafx.fxml;

    // Isso permite que o JavaFX acesse seus Controllers para clicar nos botões
    opens com.twilight.twilight_system.Controller to javafx.fxml;

    // Exporta o pacote principal para o sistema rodar
    exports com.twilight.twilight_system;

    // Exporta o pacote de controllers se precisar
    exports com.twilight.twilight_system.Controller;

    opens com.twilight.twilight_system.Model to javafx.base;
    //isso aqui eu botei pra aparecer na tabela

    requires java.sql;
    requires java.desktop; // banco de dados
}
