import todo.TodoItem;
import todo.TodoList;

import java.util.Scanner;

public class main { // Use 'Main' com 'M' maiúsculo por convenção

    public static int exibirMenu(Scanner scanner) {
        System.out.println("\n--- Lista de Afazeres ---");
        System.out.println("1 - Adicionar novo item");
        System.out.println("2 - Remover um item");
        System.out.println("3 - Listar todos os itens");
        System.out.println("0 - Sair do programa");
        System.out.print("Escolha uma opção: ");


        if (scanner.hasNextInt()) {
            int opcao = scanner.nextInt();
            scanner.nextLine();
            return opcao;
        } else {
            System.out.println("Entrada inválida. Por favor, digite um número.");
            scanner.nextLine();
            return -1;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TodoList listaDeAfazer  = new TodoList();
        int opcao;


        do {
            opcao = exibirMenu(sc);

            switch (opcao) {
                case 1:
                    System.out.print("Descrição do novo afazer: ");
                    String titulo = sc.nextLine();

                    TodoItem afazer = new TodoItem(titulo);
                    listaDeAfazer.addToList(afazer);

                    System.out.println("✅ Afazer adicionado com sucesso!");
                    break;

                case 2:
                    System.out.println("Lista atual:");



                    System.out.print("Digite o ID (número) do item para remover: ");
                    // Use nextInt() para capturar o ID
                    int id = sc.nextInt();
                    sc.nextLine(); // Consumir a quebra de linha

                    // Use o método correto da sua TodoList (assumindo que seja rmList)
                    listaDeAfazer.rmList(id);

                    System.out.println("🗑️ Item removido (ou ID inválido).");
                    break;

                case 3:
                    // Nova opção para listar (útil para o usuário)
                    System.out.println(listaDeAfazer);
                    break;

                case 0:
                    System.out.println("\n👋 Obrigado por usar o TodoList! Encerrando...");
                    break;

                default:
                    if (opcao != -1) {
                        System.out.println("Opção inválida. Tente novamente.");
                    }
            }
        } while (opcao != 0);

        sc.close();
    }
}