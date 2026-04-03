import java.util.ArrayList;
import java.util.List;

public class ServicoSolicitacoes {

    private List<Solicitacao> listaSolicitacoes;
    private int contadorCodigo = 1;

    public ServicoSolicitacoes() {
        this.listaSolicitacoes = new ArrayList<>();
    }

    public Solicitacao criarSolicitacao(String nome, String cpf, Categoria categoria,
                                        String descricao, String localizacao,
                                        Prioridade prioridade, int prazo, boolean anonima) {

        Solicitacao s = new Solicitacao(
                contadorCodigo++, nome, cpf, categoria,
                descricao, localizacao, prioridade, prazo, anonima
        );

        HistoricoStatus h = new HistoricoStatus(
                StatusSolicitacao.ABERTO,
                "Solicitação criada",
                "Sistema"
        );

        s.adicionarHistorico(h);

        listaSolicitacoes.add(s);

        return s;
    }

    public Solicitacao buscarPorCodigo(int codigo) {
        for (Solicitacao s : listaSolicitacoes) {
            if (s.getCodigo() == codigo) {
                return s;
            }
        }
        return null;
    }


    public List<Solicitacao> buscarPorCpf(String cpf) {
        List<Solicitacao> resultado = new ArrayList<>();

        for (Solicitacao s : listaSolicitacoes) {
            if (!s.isAnonima() && s.getCpfCidadao().equals(cpf)) {
                resultado.add(s);
            }
        }

        return resultado;
    }

    public List<Solicitacao> listarPorCategoria(Categoria categoria) {
        List<Solicitacao> resultado = new ArrayList<>();

        for (Solicitacao s : listaSolicitacoes) {
            if (s.getCategoria() == categoria) {
                resultado.add(s);
            }
        }

        return resultado;
    }

    public List<Solicitacao> listarPorBairro(String bairro) {
        List<Solicitacao> resultado = new ArrayList<>();

        for (Solicitacao s : listaSolicitacoes) {
            if (s.getLocalizacao().equalsIgnoreCase(bairro)) {
                resultado.add(s);
            }
        }

        return resultado;
    }

    public List<Solicitacao> listarPorPrioridade(Prioridade prioridade) {
        List<Solicitacao> resultado = new ArrayList<>();

        for (Solicitacao s : listaSolicitacoes) {
            if (s.getPrioridade() == prioridade) {
                resultado.add(s);
            }
        }

        return resultado;
    }

    public boolean atualizarStatus(int codigo, StatusSolicitacao novoStatus,
                                   String comentario, String responsavel) {

        Solicitacao s = buscarPorCodigo(codigo);

        if (s == null) {
            return false;
        }

        s.setStatusAtual(novoStatus);


        HistoricoStatus h = new HistoricoStatus(
                novoStatus,
                comentario,
                responsavel
        );

        s.adicionarHistorico(h);

        return true;
    }

    public boolean removerSolicitacao(int codigo) {
        Solicitacao s = buscarPorCodigo(codigo);

        if (s != null) {
            listaSolicitacoes.remove(s);
            return true;
        }

        return false;
    }
}