import java.util.ArrayList;

public class HistoricoSets {

    private final ArrayList<SetVolei> sets = new ArrayList<>();

    public void adicionar(SetVolei set) {
        sets.add(set);
    }

    public int tamanho() {
        return sets.size();
    }

    public SetVolei buscar(int id) {
        for (SetVolei set : sets) {
            if (set.getId() == id) {
                return set;
            }
        }
        return null;
    }

    public int consultar(String equipe) {
        int vitorias = 0;
        for (SetVolei set : sets) {
            if (set.terminou() && set.vencedor().equalsIgnoreCase(equipe)) {
                vitorias++;
            }
        }
        return vitorias;
    }

    public void listar() {
        for (SetVolei set : sets) {
            String situacao = "Em andamento";
            if (set.terminou()) {
                situacao = "Vencedor: " + set.vencedor();
            }
            System.out.printf("Set %d: %s %d x %d %s - %s%n",
                    set.getId(), set.getEquipeA(), set.getPontosA(),
                    set.getPontosB(), set.getEquipeB(), situacao);
        }
    }
}
