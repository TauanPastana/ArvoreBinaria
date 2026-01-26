public class ArvoreBinaria {

    private No raiz;
    private int size;

    public ArvoreBinaria(int valor){
        criarNoRaiz(valor);
        this.size = 0;
        

    }


    // public void InsertNo(int valor, No pai, No novo){
    //     if (novo == null) {
    //         novo = new No(valor, pai);
    //         System.out.printf("Nó criado com o valor %d ", valor);
    //         System.out.println();
            
    //     }else{System.out.println("Não foi possível criar o nó");}
    //     }

        public void addNo(int valor) throws IllegalArgumentException{
            No no = getRaiz();
            No noPai = getRaiz();
            
            while (no != null) {
                if (valor == no.getDado()) {
                    System.out.printf("O valor %d já existe", valor);
                    throw new IllegalArgumentException();
                }
                if (valor> no.getDado()) {
                    noPai = no;
                    no = no.getDireito();
                    continue;
                    
                }
                else if (valor < no.getDado()) {
                    noPai = no;
                    no = no.getEsquerdo();
                    continue;
                }
            }
                no = new No(valor, noPai);
            if (valor > noPai.getDado()) {
                noPai.setNoDireito(no);
            } else {
                noPai.setNoEsquerdo(no);
            }
                No atual = noPai;
        while (atual != null) {
            atual.atualizarAltura();
            atual = atual.getPai();
        }
            System.out.printf("Nó criado com o valor %d ", valor);
            System.out.println(noPai);
              

        }
        
    

    // public No ProcurarNo()


    public void exibirArvore(No no, String prefixo, boolean isEsquerda) {
        if (no == null) {
            return;
        }
        System.out.println(prefixo + (isEsquerda ? "├── " : "└── ") + no.getDado() + " (altura: " + no.getAltura() + ")");
        if (no.getEsquerdo() != null || no.getDireito() != null) {
            if (no.getEsquerdo() != null) {
                exibirArvore(no.getEsquerdo(), prefixo + (isEsquerda ? "│   " : "    "), true);
            }
            if (no.getDireito() != null) {
                exibirArvore(no.getDireito(), prefixo + (isEsquerda ? "│   " : "    "), false);
            }
        }
    }

    public void exibir() {
        if (raiz != null) {
            exibirArvore(raiz, "", false);  // Chamada direta para a raiz, sem imprimir separadamente
        } else {
            System.out.println("Árvore vazia.");
        }
    }

    


    

    public void criarNoRaiz(int valor){
        boolean Nopai = this.raiz == null? true:false;
        if (Nopai) {
            raiz = new No(valor, null);
            
        }else{System.out.println("Nó pai já existe");}
        

    }

    




    






    public No getRaiz() {
        return raiz;
    }

    public void setRaiz(No raiz) {
        this.raiz = raiz;
    }


    public int getSize() {
        return size;
    }

    public void setSize(){
        this.size++;
    }

    // Método para verificar se a árvore está balanceada
    public boolean isBalanceada() {
        return isBalanceada(raiz);
    }

    private boolean isBalanceada(No no) {
        
        if (no == null) {
            return true;
        }
        
        int alturaEsquerda = (no.getEsquerdo() != null) ? no.getEsquerdo().getAltura() : -1;
        int alturaDireita = (no.getDireito() != null) ? no.getDireito().getAltura() : -1;
        
        // Verifica se a diferença de altura é no máximo 1
        if (Math.abs(alturaEsquerda - alturaDireita) > 1) {
            return false;
        }
        
        // Verifica recursivamente as subárvores
        return isBalanceada(no.getEsquerdo()) && isBalanceada(no.getDireito());
    }
