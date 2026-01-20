public class App {
    public static void main(String[] args) {
        System.out.println("Hello, World!");

        ArvoreBinaria tree1 = new ArvoreBinaria(6);
        tree1.InsertNo(2, tree1.getRaiz());
        tree1.InsertNo(5, tree1.getRaiz());
        tree1.InsertNo(7, tree1.getRaiz());
        tree1.InsertNo(1, tree1.getRaiz());
        tree1.InsertNo(1, tree1.getRaiz());
        

        tree1.exibir();
    }
}
