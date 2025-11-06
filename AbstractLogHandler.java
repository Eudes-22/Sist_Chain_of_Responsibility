// Classe base abstrata para todos os Handlers de Log.
// Implementa a lógica da cadeia e o ponto de decisão.
public abstract class AbstractLogHandler implements LogHandler {
    protected LogHandler proximo;

    @Override
    public void setProximo(LogHandler proximo) {
        this.proximo = proximo;
    }

    // Caso o handler atual não processe o log,
    // ele encaminha a mensagem para o próximo da cadeia.
     protected void encaminhar(LogMessage log) {
        if (proximo != null) {
            proximo.processarLog(log);
        }
    }
}

