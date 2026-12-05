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

public class TRIEprefixoCaractere {
    No raiz;

    ArvoreTrie() {
        raiz = new No();
    } 

    //método auxiliar de busca de prefixo, retorna o nó 
    //correspondente ao último caractere do prefixo, ou null se o prefixo não existir
    private No buscarPrefixo(String prefixo)
    {
        No no = raiz;
        //fazer ate o tamanho do prefixo e enquanto existir um no
        for(int i = 0; i < prefixo.length() && no!=null; i++)
        {
            //seguir para o proximo no com esse caractere procurado
            no = no.prox[prefixo.charAt(i)];
        }
        return no;
    }

    //IMPLEMENTAR
    //método que receba uma String prefixo e um caractere c, retornando 
    //quantas palavras armazenadas na TRIE:
    //- Começam com o prefixo informado.
    //- Possuem pelo menos uma ocorrência do caractere c.
    public int contarComPrefixoECaractere(String prefixo, char c)
    {
        int r;
        No no = buscarPrefixo(prefixo);
        //retorna a posição da primeira ocorrência do caractere, se houver
        int result = prefixo.indexOf(c);
        //se prefixo nao existe na arvore
        if(no == null) return 0;
        //se encontrou c no prefixo
        if(result >= 0)
        {
            //comecar true
            r = contarC(c, no, true);
        }
        //se nao encontrou c no prefixo
        else
        {
            //comecar tambem de onde parou o buscarPrefixo, mas com false pq nao achou c mo prefixo
            r = contarC(c, no, false);
        }
        return r;
    }

    private int contarC(char c, No no, boolean encontrou)
    {
        if(no == null) return 0;

        if(no.elemento == c) encontrou = true;

        int qnt = 0;
        if(no.fim && encontrou) qnt++;
        for(int j = 0; j < 256; j++)
        {
            if(no.prox[j] != null)
            {
                qnt = qnt + contarC(c, no.prox[j], encontrou);
            }
        }
        return qnt;
    }

    /* Complexidade
    Melhor caso: O(1) prefixo nao existe na arvore logo no primeiro caractere
    Pior caso: O(P + N * K) -> O(P + N)
    P sendo o custo da busca do prefixo, N o numero de nos visitados e 
    K o tamanho de cada no, mas K é constante então O(P + N)
    */

}
