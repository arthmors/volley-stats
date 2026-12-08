public class PilhaPontos {

    private Ponto[] elementos;
    private int topo;

    public PilhaPontos(int capacidade) {
        this.elementos = new Ponto[Math.max(1, capacidade)];
        this.topo = -1;
    }

    public boolean vazia() {
        return topo == -1;
    }

    public boolean cheia() {
        return topo == elementos.length - 1;
    }

    public int tamanho() {
        return topo + 1;
    }

    public void empilhar(Ponto ponto) {
        // Aumenta a capacidade quando o vetor fica cheio.
        if (cheia()) {
            Ponto[] novo = new Ponto[elementos.length * 2];
            for (int i = 0; i <= topo; i++) {
                novo[i] = elementos[i];
            }
            elementos = novo;
        }
        topo++;
        elementos[topo] = ponto;
    }

    public Ponto desempilhar() {
        if (vazia()) {
            throw new IllegalStateException("Pilha vazia");
        }
        Ponto removido = elementos[topo];
        elementos[topo] = null;
        topo--;
        return removido;
    }

    public Ponto verTopo() {
        if (vazia()) {
            return null;
        }
        return elementos[topo];
    }

    public Ponto[] paraVetor() {
        Ponto[] copia = new Ponto[tamanho()];
        for (int i = 0; i < copia.length; i++) {
            copia[i] = elementos[topo - i];
        }
        return copia;
    }
}
