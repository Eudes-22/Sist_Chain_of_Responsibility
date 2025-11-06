import java.io.FileWriter;
import java.io.IOException;

// Handler responsável por processar logs de nível WARNING.
// Ele grava as mensagens em um arquivo de texto.
public class WarningHandler extends AbstractLogHandler {
    private static final String ARQUIVO_WARNING = "logs_warning.txt";

    @Override
    public void processarLog(LogMessage log) {
        if (log.getNivel().equalsIgnoreCase("WARNING")) {
            // Escreve a mensagem no arquivo
            try (FileWriter writer = new FileWriter(ARQUIVO_WARNING, true)) {
                writer.write(log.toString() + "\n");
                System.out.println("WARNING gravado no arquivo: " + log);
            } catch (IOException e) {
                System.out.println("Erro ao gravar WARNING: " + e.getMessage());
            }
        } else {
            // Encaminha para o próximo handler
            encaminhar(log);
        }
    }
}

