

public class No {
    private int dado;
    private No esquerdo = null;
    private No direito = null;
    private No pai = null;
    private int altura;

    public No(int dado, No pai){
        this.dado = dado;
        this.pai = pai;
        this.altura = 0;
        
    }


    public boolean isFilho(){
        boolean isfilho = esquerdo !=null || direito!=null? true: false;
        return isfilho;
    }
    


   

    

    






















    
    public int getDado() {
        return dado;
    }
    public void setDado(int dado) {
        this.dado = dado;
    }
    public No getEsquerdo() {
        return esquerdo;
    }
 
    public No getDireito() {
        return direito;
    }
  
    public No getPai() {
        return pai;
    }
    public void setPai(No pai) {
        this.pai = pai;
    }


    public int getAltura() {
        return altura;  // Retorna o valor armazenado
    }

    // Método auxiliar para atualizar a altura baseada nos filhos
    public void atualizarAltura() {
        int alturaEsquerda = (esquerdo != null) ? esquerdo.getAltura() : -1;
        int alturaDireita = (direito != null) ? direito.getAltura() : -1;
        this.altura = 1 + Math.max(alturaEsquerda, alturaDireita);
    }

    // ...existing code...

    public void setNoEsquerdo(No esquerdo) {
        this.esquerdo = esquerdo;
        if (esquerdo != null) {
            esquerdo.setPai(this);
        }
        atualizarAltura();  // Atualiza a altura após mudança
    }

    public void setNoDireito(No direito) {
        this.direito = direito;
        if (direito != null) {
            direito.setPai(this);
        }
        atualizarAltura();  // Atualiza a altura após mudança
    }



    
 


    












    


}
