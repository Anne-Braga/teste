package com.twilight.twilight_system.util;

import com.twilight.twilight_system.Model.LogEntry;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class LoggerUtil {
    // Definimos uma única constante para garantir que lemos e escrevemos no mesmo lugar
    private static final String FILE_NAME = "auditoria_sistema.txt";

    /**
     * Registra uma ação no arquivo de auditoria.
     */
    public static void registrarAcao(String emailUsuario, String acao) {
        String dataHora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
        String registro = dataHora + " | " + emailUsuario + " | " + acao + "\n";

        try (FileWriter fw = new FileWriter(FILE_NAME, true)) {
            fw.write(registro);
        } catch (IOException e) {
            System.err.println("Erro ao gravar log de auditoria: " + e.getMessage());
        }
    }

    /**
     * Lê os registros do arquivo e retorna uma lista de LogEntry para a TableView.
     */
    public static List<LogEntry> lerLogs() {
        List<LogEntry> logs = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                // O split garante que vamos dividir cada parte baseada no separador " | "
                String[] partes = linha.split(" \\| ");

                // Valida se a linha tem as 3 partes esperadas
                if (partes.length == 3) {
                    logs.add(new LogEntry(partes[0], partes[1], partes[2]));
                }
            }
        } catch (IOException e) {
            // Se o arquivo ainda não existir, apenas retorna a lista vazia
            System.out.println("Arquivo de logs não encontrado ou vazio. Criando novo.");
        }
        return logs;
    }
    public static void registrarErro(String emailUsuario, String acao, String detalheErro) {
        String dataHora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
        // Agora o registro inclui o usuário, conforme exigido
        String registro = dataHora + " | " + emailUsuario + " | " + acao + " | " + detalheErro + "\n";

        try (FileWriter fw = new FileWriter("erros_sistema.log", true)) {
            fw.write(registro);
        } catch (IOException e) {
            System.err.println("Erro crítico ao gravar log: " + e.getMessage());
        }
    }
}