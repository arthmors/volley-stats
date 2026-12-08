import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Ponto {

    public enum Tipo {
        ACE(1, "Ace"),
        BLOQUEIO(2, "Bloqueio"),
        ATAQUE(3, "Ataque"),
        ERRO_ADVERSARIO(4, "Erro do adversario");

        private final int prioridade;
        private final String descricao;

        Tipo(int prioridade, String descricao) {
            this.prioridade = prioridade;
            this.descricao = descricao;
        }

        public int getPrioridade() {
            return prioridade;
        }

        public String getDescricao() {
            return descricao;
        }
    }

    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    private final String codigo;
    private final String equipe;
    private final LocalDateTime horario;
    private final Tipo tipo;
    private final boolean equipeA;
    private final int numero;

    public Ponto(int idSet, int numero, boolean equipeA, String equipe, Tipo tipo) {
        this.codigo = "S" + idSet + "-P" + numero;
        this.equipeA = equipeA;
        this.numero = numero;
        this.equipe = equipe;
        this.horario = LocalDateTime.now();
        this.tipo = tipo;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getEquipe() {
        return equipe;
    }

    public LocalDateTime getHorario() {
        return horario;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public boolean isEquipeA() {
        return equipeA;
    }

    public int getNumero() {
        return numero;
    }

    @Override
    public String toString() {
        return String.format("%-12s | %-20s | %s | %s (%d)",
                codigo, equipe, horario.format(FORMATO), tipo.getDescricao(), tipo.getPrioridade());
    }
}
