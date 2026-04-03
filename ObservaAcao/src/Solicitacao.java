import java.util.ArrayList;
import java.util.List;

public class Solicitacao {

    private int codigo;
    private String nomeCidadao;
    private String cpfCidadao;
    private Categoria categoria;
    private String descricao;
    private String localizacao;
    private Prioridade prioridade;
    private StatusSolicitacao statusAtual;
    private int prazo;
    private boolean anonima;
    private List<HistoricoStatus> historico;

    public Solicitacao(int codigo, String nomeCidadao, String cpfCidadao, Categoria categoria,
                       String descricao, String localizacao, Prioridade prioridade,
                       int prazo, boolean anonima) {
        this.codigo = codigo;
        this.nomeCidadao = nomeCidadao;
        this.cpfCidadao = cpfCidadao;
        this.categoria = categoria;
        this.descricao = descricao;
        this.localizacao = localizacao;
        this.prioridade = prioridade;
        this.statusAtual = StatusSolicitacao.ABERTO;
        this.prazo = prazo;
        this.anonima = anonima;
        this.historico = new ArrayList<>();
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNomeCidadao() {
        return nomeCidadao;
    }

    public String getCpfCidadao() {
        return cpfCidadao;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    public StatusSolicitacao getStatusAtual() {
        return statusAtual;
    }

    public int getPrazo() {
        return prazo;
    }

    public boolean isAnonima() {
        return anonima;
    }

    public List<HistoricoStatus> getHistorico() {
        return historico;
    }

    public void setStatusAtual(StatusSolicitacao statusAtual) {
        this.statusAtual = statusAtual;
    }

    public void adicionarHistorico(HistoricoStatus item) {
        historico.add(item);
    }

    public void exibirResumo() {
        System.out.println("Código: " + codigo);
        System.out.println("Categoria: " + categoria);
        System.out.println("Status: " + statusAtual);
        System.out.println("Localização: " + localizacao);
        System.out.println("Prioridade: " + prioridade);
        System.out.println("---------------------------");
    }

    public void exibirDetalhes() {
        System.out.println("Código: " + codigo);

        if (anonima) {
            System.out.println("Solicitação anônima");
        } else {
            System.out.println("Nome: " + nomeCidadao);
            System.out.println("CPF: " + cpfCidadao);
        }

        System.out.println("Categoria: " + categoria);
        System.out.println("Descrição: " + descricao);
        System.out.println("Localização: " + localizacao);
        System.out.println("Prioridade: " + prioridade);
        System.out.println("Status atual: " + statusAtual);
        System.out.println("Prazo: " + prazo + " dias");
        System.out.println("Histórico:");

        for (HistoricoStatus item : historico) {
            item.exibirHistorico();
        }
    }
}