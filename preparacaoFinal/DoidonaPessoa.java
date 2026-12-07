/* 
Implemente o método boolean incluirPessoa(Pessoa pessoa) para inserir pessoas em 
uma estrutura composta por três níveis: T1, T2 e T3.

T1 é a tabela hash principal (tamanho tam1). O índice de inserção é obtido por 
int hashT1(String cpf) — método da própria classe para obter o índice inicial T1 
(já implementado), int rehashT1(String cpf) para resolver colisões 
(ambos já implementados).Se não houver colisão (a posição estiver vazia), a 
pessoa é armazenada diretamente em T1. 
Caso contrário: Se o tipo for "fisica", redireciona para T2. Se o tipo for 
"juridica", redireciona para T3.
T2 (pessoas físicas): tabela hash que usa hashT2(String nome) 
(também já implementado). Cada posição contém uma árvore binária de busca, 
em que cada nó representa o primeiro caractere do nome. 
Considere que os nós das árvores já existem com cada letra do Alfabeto. 
Cada nó possui: Ponteiros esq e dir para os filhos; Ponteiros inicio e fim de 
uma lista encadeada de pessoas com mesma letra inicial. Essa lista possui célula 
cabeça e as pessoas são inseridas ao final.
T3 (pessoas jurídicas): tabela hash que usa int hashT3(String nome) para obter o 
índice inicial.
Caso não seja possível inserir diretamente por haver colisão na posição da tabela, 
as pessoas são armazenadas em uma lista encadeada ordenada por CPF, sem célula 
cabeça.   
*/

class Doidona {
    T1 t1;

    NoArvore procurar(NoArvore i, Pessoa p)
    {
        if(i.letra == p.nome.charAt(0)) return i;
        else if(p.nome.charAt(0) < i.letra) return procurar(i.esq, p);
        else return procurar(i.dir, p);
    }

    //método a ser implementado
    boolean incluirPessoa(Pessoa pessoa) {
        boolean r = false;

        int pos = t1.hashT1(pessoa.cpf);
        if(t1.tabela[pos] == null) 
        {
            t1.tabela[pos] = pessoa;
            r = true;
        }
        else
        {
            pos = t1.rehashT1(pessoa.cpf);
            if(t1.tabela[pos] == null) 
            {
                t1.tabela[pos] = pessoa;
                r = true;
            }
            else
            {
                if(pessoa.tipo.equals("fisica"))
                {
                    pos = t1.t2.hashT2(pessoa.nome);
                    NoArvore no = procurar(t1.t2.raizes[pos], pessoa);
                    
                    CelulaLista nova = new CelulaLista();
                    nova.pessoa = pessoa;
                    no.fim.prox = nova;
                    no.fim = nova;
                    r = true;
                }
                else
                {
                    pos = t1.t3.hashT3(pessoa.nome);
                    if(t1.t3.tabela[pos] == null)
                    {
                        t1.t3.tabela[pos] = pessoa;
                        r = true;
                    }
                    else
                    {
                        // lista ordenada por CPF, SEM célula cabeça
                        CelulaLista nova = new CelulaLista();
                        nova.pessoa = pessoa;
                        
                        if(t1.t3.inicio == null ||
                           pessoa.cpf.compareTo(t1.t3.inicio.pessoa.cpf) < 0) 
                        {
                            //lista vazia ou novo é o menor: vira o primeiro
                            nova.prox = t1.t3.inicio;
                            t1.t3.inicio = nova;
                        } 
                        else 
                        {
                            // acha a célula anterior à posição certa
                            CelulaLista i = t1.t3.inicio;
                            while(i.prox != null &&
                                  i.prox.pessoa.cpf.compareTo(pessoa.cpf) < 0) 
                                {
                                  i = i.prox;
                                }
                            nova.prox = i.prox; // primeiro liga a nova ao resto
                            i.prox = nova;      // depois liga o anterior à nova
                        }
                        r = true;
                    }
                }
            }
        }
        return r;
    }
}

class Pessoa {
    String cpf, nome;
    String tipo; // fisica ou jurídica
}

class CelulaLista {
    Pessoa pessoa;
    CelulaLista prox;
}

class NoArvore {
    char letra;
    NoArvore esq, dir;
    CelulaLista inicio, fim;
}

class T2 {
    NoArvore[] raizes;
    int hashT2(String nome) {
        // já implementado
    }
}

class T3 {
    Pessoa[] tabela;
    CelulaLista inicio;
    int hashT3(String nome) {
        // já implementado
    }
}

class T1 {
    Pessoa[] tabela;
    T2 t2;
    T3 t3;
    int hashT1(String cpf) {
        // já implementado
    }
    int rehashT1(String cpf) {
        // já implementado
    }
}
