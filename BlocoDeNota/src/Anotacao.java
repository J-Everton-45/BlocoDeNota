import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Anotacao {

    private int id;
    private String texto;
    private LocalDateTime dataCriacao;
    private boolean removida;

    private static final DateTimeFormatter FORMATO =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public Anotacao(int id, String texto) {
        if (texto == null || texto.trim().equals("")) {
            throw new IllegalArgumentException("Texto da anotação não pode ser vazio.");
        }

        this.id = id;
        this.texto = texto;
        this.dataCriacao = LocalDateTime.now(); // data/hora no momento da criação
        this.removida = false;
    }

    public int getId() {
        return id;
    }

    public String getTexto() {
        return texto;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public boolean isRemovida() {
        return removida;
    }

    public void setTexto(String novoTexto) {
        if (removida) {
            throw new IllegalStateException("Não é possível editar: anotação está removida.");
        }
        if (novoTexto == null || novoTexto.trim().equals("")) {
            throw new IllegalArgumentException("Novo texto não pode ser vazio.");
        }
        this.texto = novoTexto;
    }

    public void removerLogicamente() {
        if (removida) {
            throw new IllegalStateException("Anotação já está removida.");
        }
        this.removida = true;
    }

    @Override
    public String toString() {
        String status = removida ? "REMOVIDA" : "ATIVA";
        return "ID: " + id +
                " | Data: " + dataCriacao.format(FORMATO) +
                " | Status: " + status +
                " | Texto: " + texto;
    }
}