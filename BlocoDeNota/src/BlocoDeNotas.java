public class BlocoDeNotas {

    private Anotacao[] anotacoes;
    private int quantidade;
    private int proximoId;

    public BlocoDeNotas() {
        anotacoes = new Anotacao[100]; // limite simples
        quantidade = 0;
        proximoId = 1;
    }

    public boolean adicionar(String texto) {
        if (quantidade >= anotacoes.length) {
            throw new IllegalStateException("Bloco cheio! Não é possível adicionar mais anotações.");
        }


        Anotacao a = new Anotacao(proximoId, texto);
        anotacoes[quantidade] = a;
        quantidade++;
        proximoId++;
        return false;
    }

    public boolean editarPorIndice(int indice, String novoTexto) {
        validarIndice(indice);


        anotacoes[indice].setTexto(novoTexto);
        return false;
    }

    public boolean removerPorIndice(int indice) {
        validarIndice(indice);


        anotacoes[indice].removerLogicamente();
        return false;
    }

    public void listarTodas() {
        boolean mostrou = false;

        for (int i = 0; i < quantidade; i++) {
            if (!anotacoes[i].isRemovida()) {
                System.out.println("Índice: " + i + " | " + anotacoes[i]);
                mostrou = true;
            }
        }

        if (!mostrou) {
            throw new IllegalStateException("Não há anotações ativas para listar.");
        }
    }

    public void buscar(String textoBusca) {
        if (textoBusca == null || textoBusca.trim().equals("")) {
            throw new IllegalArgumentException("Texto de busca não pode ser vazio.");
        }

        boolean encontrou = false;
        String busca = textoBusca.toLowerCase();

        for (int i = 0; i < quantidade; i++) {
            if (!anotacoes[i].isRemovida()) {
                String texto = anotacoes[i].getTexto().toLowerCase();
                if (texto.contains(busca)) {
                    System.out.println("Índice: " + i + " | " + anotacoes[i]);
                    encontrou = true;
                }
            }
        }

        if (!encontrou) {
            throw new IllegalStateException("Nenhuma anotação encontrada com esse texto.");
        }
    }

    private void validarIndice(int indice) {
        if (indice < 0 || indice >= quantidade) {
            throw new IndexOutOfBoundsException("Índice inválido. Use um índice entre 0 e " + (quantidade - 1) + ".");
        }
    }

    public boolean temAnotacaoAtiva() {
        return false;
    }
}