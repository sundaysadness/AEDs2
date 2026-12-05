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

    //IMPLEMENTAR
    public int contarPrefixo(String prefixo)
    {
        No no = raiz;
        //É PRECISO CHEcAR SE NO != NULL
        for(int i = 0; i < prefixo.length() && (no != null); i++)
        {
            no = no.prox[prefixo.charAt(i)];
        }
        //se no for null, o prefixo não existe
        if(no == null) return 0;

        return contar(no);
    }

    private int contar(No no) 
    {
        if(no == null) return 0;
        int quantidade = 0;
        // 1. Como contar o próprio nó, caso seja final de palavra?
        if(no.fim) quantidade++;
        // 2. Como percorrer os 256 possíveis filhos?
        for(int j = 0; j < 256 ; j++)
        {
            if(no.prox[j] != null)
            {
                // 3. Como somar a quantidade encontrada em cada filho?
                quantidade = quantidade + contar(no.prox[j]);
            }
        }
        return quantidade;
    }
}

/*
Análise de complexidade
1. Qual é a complexidade de encontrar o nó correspondente ao prefixo? 
O(P) (P tamanho do prefixo)

2. Qual é a complexidade da contagem das palavras na subárvore? 
O(N * K) (N quantidade de nós visitados, K tamanho do vetor de filhos)

3. Qual é a complexidade total no pior caso?
O(P + N * K) -> K é const -> O(P + N)

4. Qual seria o melhor caso?
O(P), quando nao tem o prefixo 
O(1) para quando o prefixo existe e ja acaba no no encontrado
*/
