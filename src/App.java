import java.util.Scanner;

public class App {

    private static int lerInt(Scanner sc, String msg) {
        while (true) {
            System.out.print(msg);
            String s = sc.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite um número inteiro.");
            }
        }
    }

    private static void menu() {
        System.out.println("\n===== ÁRVORE AVL (INTERATIVO) =====");
        System.out.println("1 - Inserir (com passos)");
        System.out.println("2 - Remover (com passos)");
        System.out.println("3 - Buscar valor");
        System.out.println("4 - Mostrar em-ordem");
        System.out.println("5 - Mostrar pós-ordem");
        System.out.println("6 - Desenhar árvore (visual)");
        System.out.println("7 - Verificar se é AVL");
        System.out.println("0 - Sair");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArvoreAVL avl = new ArvoreAVL();

        while (true) {
            menu();
            int opcao = lerInt(sc, "Escolha: ");

            switch (opcao) {
                case 1: {
                    int v = lerInt(sc, "Valor para inserir: ");
                    avl.inserirComPassos(v);
                    break;
                }
                case 2: {
                    int v = lerInt(sc, "Valor para remover: ");
                    avl.removerComPassos(v);
                    break;
                }
                case 3: {
                    int v = lerInt(sc, "Valor para buscar: ");
                    System.out.println(avl.contem(v) ? "Encontrado." : "Não encontrado.");
                    break;
                }
                case 4: {
                    System.out.print("Em-ordem: ");
                    avl.emOrdem();
                    break;
                }
                case 5: {
                    System.out.print("Pós-ordem: ");
                    avl.posOrdem();
                    break;
                }
                case 6: {
                    avl.imprimirArvore();
                    break;
                }
                case 7: {
                    System.out.println(avl.isAVL() ? "A árvore É AVL." : "A árvore NÃO é AVL.");
                    break;
                }
                case 0: {
                    System.out.println("Encerrando.");
                    sc.close();
                    return;
                }
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }
}
