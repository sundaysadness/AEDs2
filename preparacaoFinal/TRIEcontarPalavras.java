class No {
    char elemento;
    No[] prox;
    boolean fim;
    final int TAM = 256;

    No() {
        this(' ');
    }

    No(char elemento) {
        this.elemento = elemento;
        prox = new No[TAM];
        fim = false;
    }
}

public class TRIEprefixo {
     No raiz;

    ArvoreTrie() {
        raiz = new No();
    }

    public void inserir(String s) throws Exception {
        inserir(s, raiz, 0);
    }

    private void inserir(String s, No no, int i) throws Exception {

        if (i == s.length()) {
            if (no.fim) {
                throw new Exception("Erro: repetida!");
            }

            no.fim = true;

        } else {
            char c = s.charAt(i);

            if (no.prox[c] == null) {
                no.prox[c] = new No(c);
            }

            inserir(s, no.prox[c], i + 1);
        }
    }

        int contarCaracter(char c)
        {
            No no = raiz;

            if(no == null) return 0;

            return contar(no, c, false);
        }

        private int contar(No no, char c, boolean encontrou)
        {
            if(no == null) return 0;

            if(no.elemento == c) encontrou = true;

            int quantidade = 0;

            if(no.fim && encontrou) quantidade++;

            for(int j = 0; j < 256; j++)
            {
                if(no.prox[j] != null)
                {
                    quantidade = quantidade + contar(no.prox[j], c, encontrou);
                }
            }
            return quantidade;
        }

    public class TRIEcontarPalavras {}
}




/* 
Complexidade
Pior caso:
O(N * K) visitou todos os nos e todos os subnos, mas k é const
entao O(N)

Melhor caso:
O(1) -> se a trie estiver vazia, raiz nula 

*/
