class No {
    public char elemento;
    public int tamanho = 255;
    public No[] prox;
    public boolean folha;
    public int frequencia;

    public No() {
        this(' ');
    }

    public No(char elemento) {
        this.elemento = elemento;
        this.prox = new No[tamanho];
        this.folha = false;
        this.frequencia = 0;
    }
}

class ArvoreTrie {
    private No raiz;

    public ArvoreTrie() {
        raiz = new No();
    }

    public void inserir(String palavra) {
        No no = raiz;

        for (int i = 0; i < palavra.length(); i++) {
            char c = palavra.charAt(i);

            // aqui o índice é o próprio código do char (tabela ASCII, 255 posições)
            if (no.prox[c] == null) {
                no.prox[c] = new No(c);
            }

            no = no.prox[c];
        }

        no.folha = true;
        no.frequencia++;
    }
}

public class TRIEfrequencia2 {}
