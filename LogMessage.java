import java.time.LocalDateTime;

// Representa a mensagem de Log a ser processada.
// Cada log contém um nível, uma mensagem e um timestamp (data/hora).
public class LogMessage {
    private String nivel;
    private String mensagem;
    private LocalDateTime timestamp;

    // Construtor define o nível e a mensagem, e registra o momento da criação.
    public LogMessage(String nivel, String mensagem) {
        this.nivel = nivel;
        this.mensagem = mensagem;
        this.timestamp = LocalDateTime.now();
    }

    public String getNivel() {
        return nivel;
    }

    public String getMensagem() {
        return mensagem;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    // Retorna a mensagem formatada para exibição.
    @Override
    public String toString() {
        return "[" + timestamp + "] [" + nivel + "] " + mensagem;
    }
}
