// Handler responsável por processar logs de nível DEBUG.
// Sua função é apenas exibir a mensagem no console.
public class DebugHandler extends AbstractLogHandler {
    @Override
    public void processarLog(LogMessage log) {
        if (log.getNivel().equalsIgnoreCase("DEBUG")) {

            // Processa apenas mensagens DEBUG
            System.out.println("Console (DEBUG): " + log);
        } else {

             // Encaminha para o próximo handler
            encaminhar(log);
        }
    }
}

