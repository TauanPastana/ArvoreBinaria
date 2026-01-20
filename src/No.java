

public class No {
    private int dado;
    private No esquerdo = null;
    private No direito = null;
    private No pai = null;

    public No(int dado, No pai){
        this.dado = dado;
        this.pai = pai;


    }


    public boolean isSentinela(){
        boolean isSentinela = this==null? true:false;
        return isSentinela;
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
    public void setEsquerdo(No esquerdo) {
        this.esquerdo = esquerdo;
    }
    public No getDireito() {
        return direito;
    }
    public void setDireito(No direito) {
        this.direito = direito;
    }
    public No getPai() {
        return pai;
    }
    public void setPai(No pai) {
        this.pai = pai;
    }
 


    












    


}
