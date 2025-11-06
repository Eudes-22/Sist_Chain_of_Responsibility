// Handler responsável por processar logs de nível ERROR.
// Neste caso, simula o envio de uma notificação por e-mail.
public class ErrorHandler extends AbstractLogHandler {
    @Override
    public void processarLog(LogMessage log) {
        if (log.getNivel().equalsIgnoreCase("ERROR")) {
            // Simulação de envio de e-mail (sem integração real)
            System.out.println("Notificação por e-mail enviada (simulada): " + log);
        } else {
            // Como é o último da cadeia, normalmente não encaminha mais
            encaminhar(log);
        }
    }
}
