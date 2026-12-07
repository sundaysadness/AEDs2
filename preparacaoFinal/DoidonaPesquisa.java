/*
Considere uma estrutura de dados Doidona ilustrada abaixo. O primeiro nível dessa 
estrutura contém uma árvore binária composta por exatamente 26 nós cujos valores são os 
caracteres do alfabeto, que irá indexar as palavras pelo primeiro caracter. Para o 
desenho foram apresentados apenas alguns caracteres, mas considere que está toda 
preenchida. Cada nó dessa árvore tem uma referência para uma tabela hash T1, ou seja, 
temos 26 tabelas T1. Todas possuem tamanho tam1. Na figura, por questões de espaço, 
representamos apenas a T1 dos nós rotulados com os caracterse H, U e Y. A T1 de cada nó distribui seus elementos com uma função que recebe o último caracter da palavra com assinatura int hashT1(char x) que retorna (x % tam1) e trata as colisões com uma função int rehashT1(char x) que retorna (++x % tam1). Quando a função rehash não consegue tratar as colisões, a T1 de cada nó trata essas colisões com a tabela hash T2 (logicamente implementada) como área de reserva e tamanho tam2. A tabela hash T2 possui em cada posição uma lista de Strings. A função int hashT2(int x), que recebe a quantidade de caracteres da palavra, retorna (x % tam2) que é o índice da T2 com a lista onde deve ser inserida a palavra. O método de inserção mantém as palavras ordenadas nas Listas de T2. Você deve implementar o método boolean pesquisar(String nome). Sabendo que existe um ponteiro No raiz para a raiz da árvore, considere os atributos das classes:
*/

public class Doidona {
    private No raiz;

    No pesquisarNo(No i, char c)
    {
        if(i.caracter == c) return i;
        else if(c < i.caracter) return pesquisarNo(i.esq, c);
        else return pesquisarNo(i.dir, c);
    }

    int hashT1(char x)
    {
        return x % tam1;
    }

    int rehashT1(char x)
    {
        return (++x) % tam1;
    }

    int hashT2(int x)
    {
        return x % tam2;
    }

    boolean pesquisar(String nome)
    {
        No no = pesquisarNo(raiz, nome.charAt(0));
        int t = nome.length();
        int pos = hashT1(nome.charAt(t-1));
        if(nome.equals(no.t1.palavras[pos]))
        {
            return true;
        }
        else
        {
            pos = rehashT1(nome.charAt(t-1));
            if(nome.equals(no.t1.palavras[pos]))
            {
                return true;
            }
            else
            {
                pos = hashT2(t);
                 
                for(Celula i = no.t1.t2.celulast2[pos].inicio; i != null; i = i.prox)
                {
                    if(nome.equals(i.palavra))
                    {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}

public class No {
    public char caracter;
    public T1 t1;
    public No esq, dir;
}

public class T1 {
    public String palavras[];
    public T2 t2;
}

public class T2 {
    public CelulaT2 celulast2[];
}

public class CelulaT2 {
    public Celula inicio;
    public Celula fim;
}

public class Celula {
    public String palavra;
    public Celula prox;
}

