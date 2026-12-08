public class BubbleSort {

    public static void ordenar(Ponto[] vetor, int criterio) {
        // Compara os pontos vizinhos e troca quando necessario.
        int n = vetor.length;
        boolean trocou;
        for (int i = 0; i < n - 1; i++) {
            trocou = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (foraDeOrdem(vetor[j], vetor[j + 1], criterio)) {
                    Ponto auxiliar = vetor[j];
                    vetor[j] = vetor[j + 1];
                    vetor[j + 1] = auxiliar;
                    trocou = true;
                }
            }
            if (!trocou) {
                break;
            }
        }
    }
    private static boolean foraDeOrdem(Ponto a, Ponto b, int criterio) {
        if (criterio == 1) {
            if (a.getHorario().equals(b.getHorario())) {
                return a.getNumero() > b.getNumero();
            }
            return a.getHorario().isAfter(b.getHorario());
        } else if (criterio == 2) {
            return a.getTipo().getPrioridade() > b.getTipo().getPrioridade();
        } else if (criterio == 3) {
            return a.getEquipe().compareToIgnoreCase(b.getEquipe()) > 0;
        }
        return false;
    }
}
