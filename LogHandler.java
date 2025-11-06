// Interface do Handler na cadeia de responsabilidade.
// Todos os manipuladores (handlers) devem implementá-la.
public interface LogHandler {
    void setProximo(LogHandler proximo);
    void processarLog(LogMessage log);
}
