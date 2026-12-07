/*2. (Árvore Trie com Contagem de Frequência) Uma árvore Trie modificada é 
utilizada para armazenar um dicionário de palavras e, simultaneamente, 
contabilizar a frequência com que cada palavra foi inserida. Em vez de um booleano 
para indicar o fim de uma palavra, cada nó possui um campo inteiro frequencia. 
Se frequencia == 0, o caminho até ali representa apenas um prefixo. Se 
frequencia > 0, a palavra é válida e o número indica quantas vezes ela foi 
inserida.   

(a) [Conceitual] Considere uma árvore Trie inicialmente vazia. 
Desenhe a estrutura final da árvore após a inserção, nesta ordem, das seguintes
palavras:   "sol", "sol", "sal", "solar"   Dica: Indique claramente o valor de 
frequencia nos nós que encerram palavras.   

(b) [Implementação] Implemente na classe TrieFrequencia o método 
void inserir(String palavra). O método deve percorrer a árvore caractere 
por caractere. Caso o caminho para a letra não exista, um novo nó deve ser 
criado. Ao chegar no nó correspondente ao último caractere da palavra, o 
campo frequencia deve ser incrementado em 1.   
*/

class NoTrie {
    NoTrie[] filhos;
    int frequencia;

    public NoTrie() {
        this.filhos = new NoTrie[26]; // Alfabeto 'a' a 'z'
        this.frequencia = 0;
    }
}

class TrieFrequencia {
    private NoTrie raiz;

    public TrieFrequencia() {
        this.raiz = new NoTrie();
    }

    // Implemente este método
    public void inserir(String palavra) {
       //preciso:percorrer trie, criar novo no se nao existir, aumentar frequencia

        NoTrie no = raiz;
        //tamanho da palavra né
        for(int i = 0; i < palavra.length(); i++)
        {
            //o vetor filhos é um vetor de NoTrie, e o índice é que representa a 
            // letra. Você não guarda o char dentro do nó, você usa a posição no vetor 
            // para codificar qual letra é
            char c = palavra.charAt(i);
            int j = c - 'a';

            if(no.filhos[j] == null)
            {
                no.filhos[j] = new NoTrie();
            }

            no = no.filhos[j];
        }
        no.frequencia++;
    }
}

/*
m = palavra.length()
mc: O(1) nenhum no é criado, só incrementa frequencia
pc: O(m*26) -> O(m) cria um nó novo a cada caractere
*/
