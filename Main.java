import java.util.Scanner;

public class Main {

    private static final Scanner entrada = new Scanner(System.in);
    private static final HistoricoSets historico = new HistoricoSets();
    private static SetVolei set = null;

    public static void main(String[] args) {
        int opcao;
        do {
            exibirMenu();
            opcao = lerInteiro("Escolha: ");
            switch (opcao) {
                case 1:
                    novoSet();
                    break;
                case 2:
                    marcarPonto();
                    break;
                case 3:
                    desfazerPonto();
                    break;
                case 4:
                    listarPontos();
                    break;
                case 5:
                    listarOrdenado();
                    break;
                case 6:
                    mostrarPlacar();
                    break;
                case 7:
                    mostrarSetsGanhos();
                    break;
                case 8:
                    refazerPonto();
                    break;
                case 9:
                    consultarHistorico();
                    break;
                case 10:
                    estatisticas();
                    break;
                case 0:
                    System.out.println("Encerrando.");
                    break;
                default:
                    System.out.println("Opcao invalida.");
                    break;
            }
        } while (opcao != 0);
    }

    private static void exibirMenu() {
        System.out.println();
        System.out.println("========== VOLLEYSTATS ==========");
        System.out.println("1 - Novo set");
        System.out.println("2 - Marcar ponto");
        System.out.println("3 - Desfazer ultimo ponto");
        System.out.println("4 - Listar pontos (do mais recente ao mais antigo)");
        System.out.println("5 - Listar pontos ordenados (Bubble Sort)");
        System.out.println("6 - Ver placar");
        System.out.println("7 - Sets ganhos por equipe");
        System.out.println("8 - Refazer ultimo ponto");
        System.out.println("9 - Historico de sets");
        System.out.println("10 - Estatisticas do set");
        System.out.println("0 - Sair");
        System.out.println("=================================");
    }

    private static boolean temSet() {
        if (set == null) {
            System.out.println("Nenhum set em andamento. Use a opcao 1.");
            return false;
        }
        return true;
    }

    private static void novoSet() {
        if (set != null && !set.terminou()) {
            System.out.println("Finalize o set atual antes de iniciar outro.");
            return;
        }
        System.out.print("Nome da equipe A: ");
        String a = entrada.nextLine().trim();
        System.out.print("Nome da equipe B: ");
        String b = entrada.nextLine().trim();
        if (a.isEmpty() || b.isEmpty() || a.equalsIgnoreCase(b)) {
            System.out.println("Informe dois nomes diferentes.");
            return;
        }
        int limite = lerInteiro("Pontos para vencer (25 ou 15): ");
        if (limite != 25 && limite != 15) {
            System.out.println("Limite invalido.");
            return;
        }
        set = new SetVolei(historico.tamanho() + 1, a, b, limite);
        historico.adicionar(set);
        System.out.println("Set iniciado: " + a + " x " + b);
    }

    private static void marcarPonto() {
        if (!temSet()) {
            return;
        }
        if (set.terminou()) {
            System.out.println("O set ja terminou. Inicie um novo set.");
            return;
        }
        System.out.println("1 - " + set.getEquipeA());
        System.out.println("2 - " + set.getEquipeB());
        int equipe = lerInteiro("Quem pontuou: ");
        if (equipe != 1 && equipe != 2) {
            System.out.println("Equipe invalida.");
            return;
        }
        Ponto.Tipo tipo = lerTipo();
        if (tipo == null) {
            System.out.println("Tipo invalido.");
            return;
        }
        Ponto ponto = set.marcarPonto(equipe == 1, tipo);
        System.out.println("Ponto registrado: " + ponto);
        mostrarPlacar();
    }

    private static Ponto.Tipo lerTipo() {
        Ponto.Tipo[] tipos = Ponto.Tipo.values();
        for (int i = 0; i < tipos.length; i++) {
            System.out.println((i + 1) + " - " + tipos[i].getDescricao());
        }
        int escolha = lerInteiro("Tipo do ponto: ");
        if (escolha < 1 || escolha > tipos.length) {
            return null;
        }
        return tipos[escolha - 1];
    }

    private static void desfazerPonto() {
        if (!temSet()) {
            return;
        }
        Ponto removido = set.desfazerUltimoPonto();
        if (removido == null) {
            System.out.println("Nao ha pontos para desfazer.");
            return;
        }
        System.out.println("Ponto removido: " + removido);
        mostrarPlacar();
    }

    private static void listarPontos() {
        if (!temSet()) {
            return;
        }
        imprimir(set.listarPontos());
    }

    private static void listarOrdenado() {
        if (!temSet()) {
            return;
        }
        System.out.println("1 - Por horario");
        System.out.println("2 - Por tipo (prioridade)");
        System.out.println("3 - Por equipe (ordem alfabetica)");
        int criterio = lerInteiro("Criterio: ");
        if (criterio < 1 || criterio > 3) {
            System.out.println("Criterio invalido.");
            return;
        }
        imprimir(set.listarOrdenado(criterio));
    }

    private static void imprimir(Ponto[] pontos) {
        if (pontos.length == 0) {
            System.out.println("Nenhum ponto registrado.");
            return;
        }
        System.out.println("CODIGO       | EQUIPE               | DATA E HORA         | TIPO (PRIORIDADE)");
        for (Ponto p : pontos) {
            System.out.println(p);
        }
    }

    private static void mostrarPlacar() {
        if (!temSet()) {
            return;
        }
        System.out.println("SET " + set.getId() + " | " + set.getEquipeA() + " " + set.getPontosA()
                + " x " + set.getPontosB() + " " + set.getEquipeB());
        if (set.terminou()) {
            System.out.println("Vencedor: " + set.vencedor());
        }
    }

    private static void mostrarSetsGanhos() {
        System.out.print("Nome da equipe: ");
        String nome = entrada.nextLine().trim();
        System.out.println(nome + ": " + historico.consultar(nome) + " set(s) ganho(s)");
    }

    private static void refazerPonto() {
        if (!temSet()) {
            return;
        }
        Ponto ponto = set.refazerPonto();
        if (ponto == null) {
            System.out.println("Nao ha pontos para refazer.");
        } else {
            System.out.println("Ponto restaurado: " + ponto);
            mostrarPlacar();
        }
    }

    private static void consultarHistorico() {
        if (historico.tamanho() == 0) {
            System.out.println("Nenhum set cadastrado.");
            return;
        }
        historico.listar();
        int id = lerInteiro("Numero do set para ver os pontos (0 para voltar): ");
        if (id == 0) {
            return;
        }
        SetVolei escolhido = historico.buscar(id);
        if (escolhido == null) {
            System.out.println("Set nao encontrado.");
        } else {
            imprimir(escolhido.listarPontos());
        }
    }

    private static void estatisticas() {
        if (!temSet()) {
            return;
        }
        Ponto[] pontos = set.listarPontos();
        Ponto.Tipo[] tipos = Ponto.Tipo.values();
        System.out.printf("%-22s | %s | %s%n", "Tipo de ponto", set.getEquipeA(), set.getEquipeB());
        for (int i = 0; i < tipos.length; i++) {
            int a = 0;
            int b = 0;
            for (int j = 0; j < pontos.length; j++) {
                if (pontos[j].getTipo() == tipos[i]) {
                    if (pontos[j].isEquipeA()) {
                        a++;
                    } else {
                        b++;
                    }
                }
            }
            System.out.printf("%-22s | %d | %d%n", tipos[i].getDescricao(), a, b);
        }
        mostrarPlacar();
    }

    private static int lerInteiro(String mensagem) {
        System.out.print(mensagem);
        String linha = entrada.nextLine().trim();
        try {
            return Integer.parseInt(linha);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
