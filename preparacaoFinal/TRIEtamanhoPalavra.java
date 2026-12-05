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

public class TRIEtamanhoPalavra {
    No raiz;

    ArvoreTrie() {
        raiz = new No();
    } 

    public int contarPalavras(int k)
    {
        No no = raiz;

        if(no == null) return 0; //melhor caso, arvore vazia O(1)

        return contar(no, k, 0);
    }

    private int contar(No no, int k, int profundidade)
    {
        //caso base
        if(no == null) return 0;
        //variavel para acumular quantidade
        int qnt = 0;
        //verificar se representa uma palavra com tamanho desejado
        if(no.fim && profundidade == k) qnt++; //somar um em quantidade
        //percorrer filhos recursivamente
        for(int j = 0; j < 256; j++)
        {
            qnt = qnt + contar(no.prox[j], k, profundidade + 1);    
        }
        //retornar qnt
        return qnt;
    }

    //pior caso O(N * K) -> O(N)

}
