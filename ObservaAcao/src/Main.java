import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ServicoSolicitacoes servico = new ServicoSolicitacoes();
        Gestor gestor = new Gestor("admin", "123");

        int opcaoPrincipal = -1;

        while (opcaoPrincipal != 0) {
            System.out.println("\n===== INÍCIO =====");
            System.out.println("1 - Cidadao");
            System.out.println("2 - Gestor");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcaoPrincipal = sc.nextInt();
            sc.nextLine();

            if (opcaoPrincipal == 1) {
                int opcaoCidadao = -1;

                while (opcaoCidadao != 0) {
                    System.out.println("\n===== CIDADAO =====");
                    System.out.println("1 - Criar solicitacao");
                    System.out.println("2 - Consultar por protocolo");
                    System.out.println("3 - Consultar por CPF");
                    System.out.println("0 - Voltar");
                    System.out.print("Escolha: ");
                    opcaoCidadao = sc.nextInt();
                    sc.nextLine();

                    if (opcaoCidadao == 1) {
                        System.out.println("\n===== NOVA SOLICITACAO =====");

                        System.out.println("Solicitacao anonima?");
                        System.out.println("1 - Sim");
                        System.out.println("2 - Nao");
                        System.out.print("Escolha: ");
                        int opAnonima = sc.nextInt();
                        sc.nextLine();

                        boolean anonima = false;
                        if (opAnonima == 1) {
                            anonima = true;
                        }

                        String nome = "";
                        String cpf = "";

                        if (!anonima) {
                            System.out.print("Nome: ");
                            nome = sc.nextLine();

                            System.out.print("CPF: ");
                            cpf = sc.nextLine();
                        }

                        System.out.println("Categoria:");
                        System.out.println("1 - ILUMINACAO");
                        System.out.println("2 - BURACO");
                        System.out.println("3 - PODA");
                        System.out.println("4 - SAUDE");
                        System.out.println("5 - ZELADORIA");
                        System.out.println("6 - DENUNCIA");
                        System.out.print("Escolha: ");
                        int opCategoria = sc.nextInt();
                        sc.nextLine();

                        Categoria categoria = null;

                        if (opCategoria == 1) {
                            categoria = Categoria.ILUMINACAO;
                        } else if (opCategoria == 2) {
                            categoria = Categoria.BURACO;
                        } else if (opCategoria == 3) {
                            categoria = Categoria.PODA;
                        } else if (opCategoria == 4) {
                            categoria = Categoria.SAUDE;
                        } else if (opCategoria == 5) {
                            categoria = Categoria.ZELADORIA;
                        } else if (opCategoria == 6) {
                            categoria = Categoria.DENUNCIA;
                        } else {
                            System.out.println("Categoria invalida.");
                            continue;
                        }

                        System.out.print("Descricao: ");
                        String descricao = sc.nextLine();

                        System.out.print("Localizacao/Bairro: ");
                        String localizacao = sc.nextLine();

                        System.out.println("Prioridade:");
                        System.out.println("1 - BAIXA");
                        System.out.println("2 - MEDIA");
                        System.out.println("3 - ALTA");
                        System.out.print("Escolha: ");
                        int opPrioridade = sc.nextInt();
                        sc.nextLine();

                        Prioridade prioridade = null;
                        int prazo = 0;

                        if (opPrioridade == 1) {
                            prioridade = Prioridade.BAIXA;
                            prazo = 10;
                        } else if (opPrioridade == 2) {
                            prioridade = Prioridade.MEDIA;
                            prazo = 5;
                        } else if (opPrioridade == 3) {
                            prioridade = Prioridade.ALTA;
                            prazo = 2;
                        } else {
                            System.out.println("Prioridade invalida.");
                            continue;
                        }

                        Solicitacao s = servico.criarSolicitacao(
                                nome, cpf, categoria, descricao, localizacao, prioridade, prazo, anonima
                        );

                        System.out.println("Solicitacao criada com sucesso.");
                        System.out.println("Codigo do protocolo: " + s.getCodigo());
                    }

                    else if (opcaoCidadao == 2) {
                        System.out.print("Digite o protocolo: ");
                        int codigo = sc.nextInt();
                        sc.nextLine();

                        Solicitacao s = servico.buscarPorCodigo(codigo);

                        if (s != null) {
                            s.exibirDetalhes();
                        } else {
                            System.out.println("Solicitacao nao encontrada.");
                        }
                    }

                    else if (opcaoCidadao == 3) {
                        System.out.print("Digite o CPF: ");
                        String cpf = sc.nextLine();

                        List<Solicitacao> lista = servico.buscarPorCpf(cpf);

                        if (lista.size() == 0) {
                            System.out.println("Nenhuma solicitacao encontrada.");
                        } else {
                            for (Solicitacao s : lista) {
                                System.out.println("Nome: " + s.getNomeCidadao());
                                System.out.println("Codigo: " + s.getCodigo());
                                System.out.println("Status: " + s.getStatusAtual());
                                System.out.println("----------------------");
                            }
                        }
                    }
                }
            }

            else if (opcaoPrincipal == 2) {
                System.out.println("\n===== LOGIN GESTOR =====");
                System.out.print("Login: ");
                String nomeGestor = sc.nextLine();

                System.out.print("Senha: ");
                String senhaGestor = sc.nextLine();

                if (gestor.autenticar(nomeGestor, senhaGestor)) {
                    int opcaoGestor = -1;

                    while (opcaoGestor != 0) {
                        System.out.println("\n===== GESTOR =====");
                        System.out.println("1 - Listar por categoria");
                        System.out.println("2 - Listar por bairro");
                        System.out.println("3 - Listar por prioridade");
                        System.out.println("4 - Atualizar status");
                        System.out.println("5 - Remover solicitacao");
                        System.out.println("0 - Voltar");
                        System.out.print("Escolha: ");
                        opcaoGestor = sc.nextInt();
                        sc.nextLine();

                        if (opcaoGestor == 1) {
                            System.out.println("Categoria:");
                            System.out.println("1 - ILUMINACAO");
                            System.out.println("2 - BURACO");
                            System.out.println("3 - PODA");
                            System.out.println("4 - SAUDE");
                            System.out.println("5 - ZELADORIA");
                            System.out.println("6 - DENUNCIA");
                            System.out.print("Escolha: ");
                            int op = sc.nextInt();
                            sc.nextLine();

                            Categoria categoria = null;

                            if (op == 1) {
                                categoria = Categoria.ILUMINACAO;
                            } else if (op == 2) {
                                categoria = Categoria.BURACO;
                            } else if (op == 3) {
                                categoria = Categoria.PODA;
                            } else if (op == 4) {
                                categoria = Categoria.SAUDE;
                            } else if (op == 5) {
                                categoria = Categoria.ZELADORIA;
                            } else if (op == 6) {
                                categoria = Categoria.DENUNCIA;
                            }

                            List<Solicitacao> lista = servico.listarPorCategoria(categoria);

                            if (lista.size() == 0) {
                                System.out.println("Nenhuma solicitacao encontrada.");
                            } else {
                                for (Solicitacao s : lista) {
                                    s.exibirResumo();
                                }
                            }
                        }

                        else if (opcaoGestor == 2) {
                            System.out.print("Digite o bairro/localizacao: ");
                            String bairro = sc.nextLine();

                            List<Solicitacao> lista = servico.listarPorBairro(bairro);

                            if (lista.size() == 0) {
                                System.out.println("Nenhuma solicitacao encontrada.");
                            } else {
                                for (Solicitacao s : lista) {
                                    s.exibirResumo();
                                }
                            }
                        }

                        else if (opcaoGestor == 3) {
                            System.out.println("Prioridade:");
                            System.out.println("1 - BAIXA");
                            System.out.println("2 - MEDIA");
                            System.out.println("3 - ALTA");
                            System.out.print("Escolha: ");
                            int op = sc.nextInt();
                            sc.nextLine();

                            Prioridade prioridade = null;

                            if (op == 1) {
                                prioridade = Prioridade.BAIXA;
                            } else if (op == 2) {
                                prioridade = Prioridade.MEDIA;
                            } else if (op == 3) {
                                prioridade = Prioridade.ALTA;
                            }

                            List<Solicitacao> lista = servico.listarPorPrioridade(prioridade);

                            if (lista.size() == 0) {
                                System.out.println("Nenhuma solicitacao encontrada.");
                            } else {
                                for (Solicitacao s : lista) {
                                    s.exibirResumo();
                                }
                            }
                        }

                        else if (opcaoGestor == 4) {
                            System.out.print("Digite o codigo da solicitacao: ");
                            int codigo = sc.nextInt();
                            sc.nextLine();

                            System.out.println("Novo status:");
                            System.out.println("1 - ABERTO");
                            System.out.println("2 - TRIAGEM");
                            System.out.println("3 - EM_EXECUCAO");
                            System.out.println("4 - RESOLVIDO");
                            System.out.println("5 - ENCERRADO");
                            System.out.print("Escolha: ");
                            int opStatus = sc.nextInt();
                            sc.nextLine();

                            StatusSolicitacao novoStatus = null;

                            if (opStatus == 1) {
                                novoStatus = StatusSolicitacao.ABERTO;
                            } else if (opStatus == 2) {
                                novoStatus = StatusSolicitacao.TRIAGEM;
                            } else if (opStatus == 3) {
                                novoStatus = StatusSolicitacao.EM_EXECUCAO;
                            } else if (opStatus == 4) {
                                novoStatus = StatusSolicitacao.RESOLVIDO;
                            } else if (opStatus == 5) {
                                novoStatus = StatusSolicitacao.ENCERRADO;
                            } else {
                                System.out.println("Status invalido.");
                                continue;
                            }

                            System.out.print("Digite um comentario obrigatorio: ");
                            String comentario = sc.nextLine();

                            if (comentario.equals("")) {
                                System.out.println("Comentario obrigatorio.");
                            } else {
                                boolean atualizou = servico.atualizarStatus(codigo, novoStatus, comentario, "admin");

                                if (atualizou) {
                                    System.out.println("Status atualizado com sucesso.");
                                } else {
                                    System.out.println("Solicitacao nao encontrada.");
                                }
                            }
                        }

                        else if (opcaoGestor == 5) {
                            System.out.print("Digite o codigo da solicitacao: ");
                            int codigo = sc.nextInt();
                            sc.nextLine();

                            boolean removeu = servico.removerSolicitacao(codigo);

                            if (removeu) {
                                System.out.println("Solicitacao removida com sucesso.");
                            } else {
                                System.out.println("Solicitacao nao encontrada.");
                            }
                        }
                    }
                } else {
                    System.out.println("Login invalido.");
                }
            }

            else if (opcaoPrincipal == 0) {
                System.out.println("Sistema encerrado.");
            }

            else {
                System.out.println("Opcao invalida.");
            }
        }

        sc.close();
    }
}