import java.util.ArrayList;
import java.util.List;

// Handler responsável por processar logs de nível INFO.
// Ele armazena as mensagens em uma lista em memória.
public class InfoHandler extends AbstractLogHandler {
    private List<LogMessage> logsInfo = new ArrayList<>();

    @Override
    public void processarLog(LogMessage log) {
        if (log.getNivel().equalsIgnoreCase("INFO")) {
            // Adiciona o log à lista e mostra no console
            logsInfo.add(log);
            System.out.println("INFO armazenado em memória: " + log);
        } else {
            // Encaminha para o próximo handler
            encaminhar(log);
        }
    }

    //Exibe todos os logs INFO armazenados.
    public void exibirLogsInfo() {
        System.out.println("\n--- Logs INFO armazenados ---");
        for (LogMessage log : logsInfo) {
            System.out.println(log);
        }
    }
}

