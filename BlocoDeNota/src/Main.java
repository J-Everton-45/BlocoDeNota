import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BlocoDeNotas bloco = new BlocoDeNotas();

        int opcao = 0;

        while (opcao != 6) {
            System.out.println("\n=== BLOCO DE NOTAS ===");
            System.out.println("1 - Adicionar anotação");
            System.out.println("2 - Editar anotação (por índice)");
            System.out.println("3 - Remover anotação (deleção lógica, por índice)");
            System.out.println("4 - Buscar anotação (texto parcial)");
            System.out.println("5 - Listar anotações");
            System.out.println("6 - Sair");
            System.out.print("Escolha: ");

            String opTxt = sc.nextLine();

            try {
                opcao = Integer.parseInt(opTxt);

                if (opcao == 1) {
                    System.out.print("Digite o texto: ");
                    String texto = sc.nextLine();


                    bloco.adicionar(texto);
                    System.out.println("Anotação adicionada!");

                } else if (opcao == 2) {
                    System.out.print("Índice para editar: ");
                    int indice = Integer.parseInt(sc.nextLine());

                    System.out.print("Novo texto: ");
                    String novoTexto = sc.nextLine();

                    bloco.editarPorIndice(indice, novoTexto);
                    System.out.println("Anotação editada!");

                } else if (opcao == 3) {
                    System.out.print("Índice para remover: ");
                    int indice = Integer.parseInt(sc.nextLine());


                    bloco.removerPorIndice(indice);
                    System.out.println("Anotação removida (deleção lógica)!");

                } else if (opcao == 4) {
                    System.out.print("Texto de busca: ");
                    String busca = sc.nextLine();


                    bloco.buscar(busca);

                } else if (opcao == 5) {

                    bloco.listarTodas();

                } else if (opcao == 6) {
                    System.out.println("Saindo...");

                } else {
                    System.out.println("Opção inválida! Digite de 1 a 6.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Erro: você digitou algo que não é número onde precisava ser número.");

            } catch (IndexOutOfBoundsException e) {
                System.out.println("Erro: " + e.getMessage());

            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());

            } catch (IllegalStateException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }

        sc.close();
    }
}