class No {
    char elemento;
    Celula primeiro; // Celula cabeca
    Celula ultimo;
    boolean fimPalavra;
}

class Celula {
    char elemento;
    Celula prox;
    No no;
}

/*
Considere uma árvore trie que aceita prefixos compartilhados, implementada pela 
classe ArvoreTrie. Cada nó representa um caractere, e os caminhos da raiz até 
os nós com fimPalavra = true correspondem a palavras válidas. A estrutura 
utiliza uma lista encadeada com célula cabeça (Celula) para armazenar os nós 
filhos, conforme apresentado nas classes a seguir.Implemente, em Java, o método 
boolean existe(String inicio, String fim) na classe ArvoreTrie. 

Este método deve retornar true se houver pelo menos uma palavra completa na 
árvore que comece com a string inicio (prefixo) e termine com a 
string fim (sufixo), e false caso contrário.   

Observação: É necessário percorrer a sub-árvore que 
inicia após o prefixo, verificando se em algum caminho é encontrado o sufixo 
fim. Você sabia que a classe String de Java possui o método 
endsWith(String suffix) que verifica se a string termina com o sufixo 
especificado e retorna um valor booleano (true ou false)?   
*/

class TRIEprefixoSufixo {

    No raiz;

    //ideia dessa arvore TRIE != TRIE com hash ou com vetor
    //existe uma alternância entre No e entre Lista, cada No tem uma lista
    //vc olha pra um No e, para avançar dele, olha pras opções disponiveis
    //que estao na lista, de lá hávera endereço para outro No, que tera outra lista

    //IMPLEMENTAR
    public boolean existe(String inicio, String fim) {
        //dado um no
        No no = raiz;
        //percorrer caractere por caractere do prefixo
        for(int i = 0; i < inicio.length(); i++) 
        {
            No proximo = null;
            //percorrer a lista desse no
            for(Celula c = no.primeiro.prox; c != null; c = c.prox) 
            {
                //para achar onde esta o proximo caractere
                if(c.elemento == inicio.charAt(i)) 
                {
                    proximo = c.no;
                }
            }
            //se nao existir no com proximo caractere
            if(proximo == null) 
            {
                return false;
            }
            //ir para o proximo no
            no = proximo;
        }
        //aqui, no é o nó onde o prefixo termina

        return explorar(no, inicio, fim);
        /*preciso: a partir do no depois do prefixo, percorrer todas as posições
        da lista desse no e percorrer toda a arvore até achar uma palavra (no.fim)
        checar se ela termina com sufixo
        */
    }

    private boolean explorar(No no, String palavra, String fim)
    {
        //1. O que verificar neste nó, antes de olhar os filhos?
        //verificar condicao
        if(no.fimPalavra && palavra.endsWith(fim)) return true;
        //2. Para cada placa da lista deste nó:
        for(Celula c = no.primeiro.prox; c != null; c = c.prox) 
        {
            //3. Qual palavra eu levo para o filho?
            boolean r = explorar(c.no, palavra + c.elemento, fim);
            if(r) return true;
        }
        //4. Se nada deu certo, o que retorno?
        return false;
    }

    //pior caso: prefixo -> O(P * L)
    //           explorar -> O(N * ())
    //                       O(P + H) tamanho do prefixo + altura
    //                       O(F) para verificar sufixo de cada nó
    //                total: O(P*L + N *(P + H + F))
}


