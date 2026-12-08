public class SetVolei {

    public static final int PONTOS_PARA_VENCER = 25;

    private final int id;
    private final int limite;
    private int sequencia;
    private final PilhaPontos desfeitos;
    private final String equipeA;
    private final String equipeB;
    private final PilhaPontos pilha;
    private int pontosA;
    private int pontosB;

    public SetVolei(int id, String equipeA, String equipeB, int limite) {
        this.id = id;
        this.limite = limite;
        this.desfeitos = new PilhaPontos(10);
        this.equipeA = equipeA;
        this.equipeB = equipeB;
        this.pilha = new PilhaPontos(2 * PONTOS_PARA_VENCER);
        this.pontosA = 0;
        this.pontosB = 0;
    }

    public String getEquipeA() {
        return equipeA;
    }

    public String getEquipeB() {
        return equipeB;
    }

    public int getPontosA() {
        return pontosA;
    }

    public int getPontosB() {
        return pontosB;
    }

    public boolean terminou() {
        return (pontosA >= limite || pontosB >= limite)
                && Math.abs(pontosA - pontosB) >= 2;
    }

    public String vencedor() {
        if (!terminou()) {
            return null;
        }
        if (pontosA > pontosB) {
            return equipeA;
        }
        if (pontosB > pontosA) {
            return equipeB;
        }
        return null;
    }

    public Ponto marcarPonto(boolean paraEquipeA, Ponto.Tipo tipo) {
        if (terminou()) {
            throw new IllegalStateException("O set ja terminou");
        }
        sequencia++;
        Ponto ponto;
        if (paraEquipeA) {
            pontosA++;
            ponto = new Ponto(id, sequencia, true, equipeA, tipo);
        } else {
            pontosB++;
            ponto = new Ponto(id, sequencia, false, equipeB, tipo);
        }
        pilha.empilhar(ponto);
        // Um novo ponto invalida os pontos desfeitos.
        while (!desfeitos.vazia()) {
            desfeitos.desempilhar();
        }
        return ponto;
    }

    public Ponto desfazerUltimoPonto() {
        if (pilha.vazia()) {
            return null;
        }
        Ponto removido = pilha.desempilhar();
        if (removido.isEquipeA()) {
            pontosA--;
        } else {
            pontosB--;
        }
        desfeitos.empilhar(removido);
        return removido;
    }

    public Ponto refazerPonto() {
        if (terminou() || desfeitos.vazia()) {
            return null;
        }
        Ponto ponto = desfeitos.desempilhar();
        pilha.empilhar(ponto);
        if (ponto.isEquipeA()) {
            pontosA++;
        } else {
            pontosB++;
        }
        return ponto;
    }

    public int getId() {
        return id;
    }

    public int getLimite() {
        return limite;
    }

    public Ponto[] listarPontos() {
        return pilha.paraVetor();
    }

    public Ponto[] listarOrdenado(int criterio) {
        // Ordena uma copia para manter a ordem original da pilha.
        Ponto[] vetor = pilha.paraVetor();
        BubbleSort.ordenar(vetor, criterio);
        return vetor;
    }

    public int totalPontos() {
        return pilha.tamanho();
    }
}
