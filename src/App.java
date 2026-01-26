public class App {
    public static void main(String[] args) {
        

        ArvoreBinaria tree1 = new ArvoreBinaria(6);

        try {
            tree1.addNo(2);
            tree1.addNo(5);
            tree1.addNo(7);
            tree1.addNo(1);
            tree1.addNo(4);
            tree1.addNo(8);
            tree1.addNo(3);
            
        } catch (Exception e) {
            System.out.println(" Erro ao adicionar\n");
        }

        tree1.exibir();
        
        

        
    }
}
