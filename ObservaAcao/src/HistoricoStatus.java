import java.time.LocalDateTime;

public class HistoricoStatus {

    private LocalDateTime dataHora;
    private StatusSolicitacao status;
    private String comentario;
    private String responsavel;

    public HistoricoStatus(StatusSolicitacao status, String comentario, String responsavel) {
        this.dataHora = LocalDateTime.now();
        this.status = status;
        this.comentario = comentario;
        this.responsavel = responsavel;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public StatusSolicitacao getStatus() {
        return status;
    }

    public String getComentario() {
        return comentario;
    }

    public String getResponsavel() {
        return responsavel;
    }

    public void exibirHistorico() {
        System.out.println("Data: " + dataHora);
        System.out.println("Status: " + status);
        System.out.println("Comentário: " + comentario);
        System.out.println("Responsável: " + responsavel);
        System.out.println("---------------------------");
    }
}