import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

class Exercicio3 {
    private static String destino = "console"; // Pode ser "console" ou "arquivo"
    private static final String ARQUIVO_LOG = "logs.txt";

    public static void configurarDestino(String novoDestino) {
        destino = novoDestino;
    }

    private static void registrarLog(String nivel, String mensagem) {
        String log = String.format("[%s] [%s] %s", LocalDateTime.now(), nivel, mensagem);
        if (destino.equalsIgnoreCase("arquivo")) {
            try (FileWriter writer = new FileWriter(ARQUIVO_LOG, true)) {
                writer.write(log + System.lineSeparator());
            } catch (IOException e) {
                System.err.println("Erro ao escrever no arquivo de log: " + e.getMessage());
            }
        } else {
            System.out.println(log);
        }
    }

    public static void logInfo(String mensagem) {
        registrarLog("INFO", mensagem);
    }

    public static void logAviso(String mensagem) {
        registrarLog("AVISO", mensagem);
    }

    public static void logErro(String mensagem) {
        registrarLog("ERRO", mensagem);
    }

    public static void main(String[] args) {
        logInfo("Sistema iniciado.");
        logAviso("Conexão instável detectada.");
        configurarDestino("arquivo");
        logErro("Falha crítica ao salvar os dados!");
    }
}