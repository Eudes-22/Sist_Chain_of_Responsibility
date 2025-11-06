// Classe principal do sistema de logs.
// Configura a cadeia de responsabilidade e realiza testes com diferentes níveis de log.
public class Main {
    public static void main(String[] args) {
        // Criação dos handlers
        DebugHandler debugHandler = new DebugHandler();
        InfoHandler infoHandler = new InfoHandler();
        WarningHandler warningHandler = new WarningHandler();
        ErrorHandler errorHandler = new ErrorHandler();

        // Configuração da cadeia: Debug → Info → Warning → Error
        debugHandler.setProximo(infoHandler);
        infoHandler.setProximo(warningHandler);
        warningHandler.setProximo(errorHandler);

        // Envio de logs para teste
        debugHandler.processarLog(new LogMessage("DEBUG", "Mensagem de depuração"));
        debugHandler.processarLog(new LogMessage("INFO", "Sistema iniciado com sucesso"));
        debugHandler.processarLog(new LogMessage("WARNING", "Uso de memória acima do normal"));
        debugHandler.processarLog(new LogMessage("ERROR", "Falha ao conectar ao banco de dados"));

        // Exibir logs INFO armazenados
        infoHandler.exibirLogsInfo();
    }
}

