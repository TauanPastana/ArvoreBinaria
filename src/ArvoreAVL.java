public class ArvoreAVL {

    private No raiz;

    // ===== Auxiliares =====
    private int altura(No no) {
        return (no == null) ? -1 : no.altura;
    }

    private void atualizarAltura(No no) {
        no.altura = 1 + Math.max(altura(no.esquerdo), altura(no.direito));
    }

    private int fatorBalanceamento(No no) {
        return (no == null) ? 0 : (altura(no.esquerdo) - altura(no.direito));
    }

    // ===== Rotações (com log) =====
    private No rotacaoDireita(No y, boolean log) {
        if (log) System.out.println(">> Rotação à Direita (LL) em " + y.valor);

        No x = y.esquerdo;
        No t2 = x.direito;

        x.direito = y;
        y.esquerdo = t2;

        atualizarAltura(y);
        atualizarAltura(x);

        return x;
    }

    private No rotacaoEsquerda(No x, boolean log) {
        if (log) System.out.println(">> Rotação à Esquerda (RR) em " + x.valor);

        No y = x.direito;
        No t2 = y.esquerdo;

        y.esquerdo = x;
        x.direito = t2;

        atualizarAltura(x);
        atualizarAltura(y);

        return y;
    }

    // ===== Inserção (passo-a-passo) =====
    public void inserirComPassos(int valor) {
        System.out.println("\n=== Inserindo " + valor + " ===");
        raiz = inserir(raiz, valor, true);
        System.out.println("Estado da árvore após inserção:");
        imprimirArvore();
        System.out.println();
    }

    public void inserir(int valor) {
        raiz = inserir(raiz, valor, false);
    }

    private No inserir(No no, int valor, boolean log) {
        if (no == null) {
            if (log) System.out.println("Criando nó " + valor + ".");
            return new No(valor);
        }

        if (log) System.out.println("Comparando " + valor + " com nó " + no.valor + ".");

        if (valor < no.valor) {
            if (log) System.out.println("-> Vai para a esquerda de " + no.valor + ".");
            no.esquerdo = inserir(no.esquerdo, valor, log);
        } else if (valor > no.valor) {
            if (log) System.out.println("-> Vai para a direita de " + no.valor + ".");
            no.direito = inserir(no.direito, valor, log);
        } else {
            if (log) System.out.println("Valor " + valor + " já existe. Não insere duplicado.");
            return no;
        }

        atualizarAltura(no);
        int fb = fatorBalanceamento(no);

        if (log) {
            System.out.println("Atualizando nó " + no.valor + ": altura=" + no.altura + ", FB=" + fb + ".");
        }

        // Casos de rotação (pelo valor inserido)
        // LL
        if (fb > 1 && valor < no.esquerdo.valor) {
            if (log) System.out.println("Desbalanceamento LL detectado em " + no.valor + ".");
            return rotacaoDireita(no, log);
        }

        // RR
        if (fb < -1 && valor > no.direito.valor) {
            if (log) System.out.println("Desbalanceamento RR detectado em " + no.valor + ".");
            return rotacaoEsquerda(no, log);
        }

        // LR
        if (fb > 1 && valor > no.esquerdo.valor) {
            if (log) System.out.println("Desbalanceamento LR detectado em " + no.valor + " (rotaciona esquerda no filho, depois direita).");
            no.esquerdo = rotacaoEsquerda(no.esquerdo, log);
            return rotacaoDireita(no, log);
        }

        // RL
        if (fb < -1 && valor < no.direito.valor) {
            if (log) System.out.println("Desbalanceamento RL detectado em " + no.valor + " (rotaciona direita no filho, depois esquerda).");
            no.direito = rotacaoDireita(no.direito, log);
            return rotacaoEsquerda(no, log);
        }

        return no;
    }

    // ===== Remoção (passo-a-passo) =====
    public void removerComPassos(int valor) {
        System.out.println("\n=== Removendo " + valor + " ===");
        raiz = remover(raiz, valor, true);
        System.out.println("Estado da árvore após remoção:");
        imprimirArvore();
        System.out.println();
    }

    public void remover(int valor) {
        raiz = remover(raiz, valor, false);
    }

    private No remover(No no, int valor, boolean log) {
        if (no == null) {
            if (log) System.out.println("Valor " + valor + " não encontrado.");
            return null;
        }

        if (log) System.out.println("Comparando " + valor + " com nó " + no.valor + ".");

        if (valor < no.valor) {
            if (log) System.out.println("-> Vai para a esquerda de " + no.valor + ".");
            no.esquerdo = remover(no.esquerdo, valor, log);
        } else if (valor > no.valor) {
            if (log) System.out.println("-> Vai para a direita de " + no.valor + ".");
            no.direito = remover(no.direito, valor, log);
        } else {
            if (log) System.out.println("Encontrou o nó " + no.valor + ". Iniciando remoção...");

            // 0 ou 1 filho
            if (no.esquerdo == null || no.direito == null) {
                No filho = (no.esquerdo != null) ? no.esquerdo : no.direito;

                if (filho == null) {
                    if (log) System.out.println("-> Nó era folha. Removendo diretamente.");
                    no = null;
                } else {
                    if (log) System.out.println("-> Nó tinha 1 filho. Substituindo pelo filho " + filho.valor + ".");
                    no = filho;
                }
            } else {
                // 2 filhos: substitui pelo sucessor (menor da direita)
                No sucessor = minValor(no.direito);
                if (log) System.out.println("-> Nó tinha 2 filhos. Sucessor em-ordem: " + sucessor.valor + ".");
                no.valor = sucessor.valor;
                no.direito = remover(no.direito, sucessor.valor, log);
            }
        }

        if (no == null) return null;

        atualizarAltura(no);
        int fb = fatorBalanceamento(no);

        if (log) {
            System.out.println("Reavaliando nó " + no.valor + ": altura=" + no.altura + ", FB=" + fb + ".");
        }

        // Casos de rotação (após remoção, baseado no FB dos filhos)
        // LL
        if (fb > 1 && fatorBalanceamento(no.esquerdo) >= 0) {
            if (log) System.out.println("Desbalanceamento LL detectado em " + no.valor + " (pós-remoção).");
            return rotacaoDireita(no, log);
        }

        // LR
        if (fb > 1 && fatorBalanceamento(no.esquerdo) < 0) {
            if (log) System.out.println("Desbalanceamento LR detectado em " + no.valor + " (pós-remoção).");
            no.esquerdo = rotacaoEsquerda(no.esquerdo, log);
            return rotacaoDireita(no, log);
        }

        // RR
        if (fb < -1 && fatorBalanceamento(no.direito) <= 0) {
            if (log) System.out.println("Desbalanceamento RR detectado em " + no.valor + " (pós-remoção).");
            return rotacaoEsquerda(no, log);
        }

        // RL
        if (fb < -1 && fatorBalanceamento(no.direito) > 0) {
            if (log) System.out.println("Desbalanceamento RL detectado em " + no.valor + " (pós-remoção).");
            no.direito = rotacaoDireita(no.direito, log);
            return rotacaoEsquerda(no, log);
        }

        return no;
    }

    private No minValor(No no) {
        No atual = no;
        while (atual != null && atual.esquerdo != null) {
            atual = atual.esquerdo;
        }
        return atual;
    }

    // ===== Busca =====
    public boolean contem(int valor) {
        return contem(raiz, valor);
    }

    private boolean contem(No no, int valor) {
        if (no == null) return false;
        if (valor < no.valor) return contem(no.esquerdo, valor);
        if (valor > no.valor) return contem(no.direito, valor);
        return true;
    }

    // ===== Percursos =====
    public void emOrdem() {
        emOrdem(raiz);
        System.out.println();
    }

    private void emOrdem(No no) {
        if (no != null) {
            emOrdem(no.esquerdo);
            System.out.print(no.valor + " ");
            emOrdem(no.direito);
        }
    }

    public void posOrdem() {
        posOrdem(raiz);
        System.out.println();
    }

    private void posOrdem(No no) {
        if (no != null) {
            posOrdem(no.esquerdo);
            posOrdem(no.direito);
            System.out.print(no.valor + " ");
        }
    }

    // ===== Validação AVL =====
    public boolean isAVL() {
        return isAVL(raiz);
    }

    private boolean isAVL(No no) {
        if (no == null) return true;
        int fb = Math.abs(fatorBalanceamento(no));
        return fb <= 1 && isAVL(no.esquerdo) && isAVL(no.direito);
    }

    // ===== Visualização =====
    public void imprimirArvore() {
        if (raiz == null) {
            System.out.println("(vazia)");
            return;
        }
        imprimirArvore(raiz, "", true);
    }

    private void imprimirArvore(No no, String prefixo, boolean ehUltimo) {
        if (no == null) return;

        // imprime primeiro o ramo direito (para ficar “de lado”)
        imprimirArvore(no.direito, prefixo + (ehUltimo ? "│   " : "    "), false);

        String conector = ehUltimo ? "└── " : "┌── ";
        System.out.println(prefixo + conector + no.valor + " (h=" + no.altura + ", FB=" + fatorBalanceamento(no) + ")");

        imprimirArvore(no.esquerdo, prefixo + (ehUltimo ? "    " : "│   "), true);
    }
}
