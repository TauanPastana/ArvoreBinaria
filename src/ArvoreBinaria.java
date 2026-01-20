

public class ArvoreBinaria {

    private No raiz;
    private int size;

    public ArvoreBinaria(int valor){
        this.size = 0;
        criarNoRaiz(valor);

    }


    public No InsertNo(int valor, No no){
        
        if (no == null) {
            return new No(valor, no);
        }
        if (valor > no.getDado()) {
            no.setDireito(InsertNo(valor, no.getDireito()));
        }
        else if (valor < no.getDado()) {
            no.setEsquerdo(InsertNo(valor, no.getEsquerdo()));
        }else{
            System.out.printf("Elemento %d já existe em um nó", valor);
        }
        
        return no;
    }


    public void exibirArvore(No no, String prefixo, boolean isEsquerda) {
        if (no == null || no.isSentinela()) {
            return;
        }
        System.out.println(prefixo + (isEsquerda ? "├── " : "└── ") + no.getDado());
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
        if (raiz != null && !raiz.isSentinela()) {
            System.out.println(raiz.getDado());
            exibirArvore(raiz.getEsquerdo(), "", true);
            exibirArvore(raiz.getDireito(), "", false);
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

    





}
