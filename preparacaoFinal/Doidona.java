/*
Implemente o método void inserirVeiculo(Veiculo veiculo) para inserir 
veículos em uma estrutura composta por três níveis: uma Árvore Binária, 
uma tabela T1 e uma tabela T2:
Árvore Binária: A inserção começa na Doidona.raiz, que é uma Árvore Binária 
de Busca indexada pelo primeiro caractere da placa do veículo. Cada nó (No) 
da árvore possui um ponteiro para a estrutura T1.
T1 (Tabela Hash Primária): Após encontrar o nó na árvore, a inserção 
continua na tabela hash T1 associada a este nó. O índice inicial é obtido por 
int hashT1(String placa) e colisões são resolvidas através do rehash int 
rehashT1(String placa) (ambos já implementados). Se houverem 
colisões nas duas tentativas em T1, a inserção deve ser direcionada para T2 
(área reserva virtual).
T2 (Tabela Hash Secundária): A inserção é realizada 
na tabela T2 da estrutura T1. O índice é obtido por hashT2(String chassi) 
(já implementado). Cada posição de T2 (Lista[] tabela) contém uma Lista 
Encadeada de Veículos (Lista), que possui célula cabeça e os veículos são 
inseridos ao final.Não é permitido adicionar novos atributos às classes 
existentes.   
*/
class Doidona {
    No raiz;
    
    No pesquisar(No i, char c)
    {
        if(i == null) return null;
        if(i.letra == c) return i;
        else
        {
            if(c < i.letra) return pesquisar(i.esq, c);
            else return pesquisar(i.dir, c);
        }
    }

    //MÉTODO A SER IMPLEMENTADO
    void inserirVeiculo(Veiculo veiculo) 
    {
        /*preciso: 
        - achar no ABB equivalente ao 1 caractere da placa
        - inserção em T1 associada ao no, 1 indice hashT1, colisao rehahsT1
        - se ainda tiver colisao, area reserva T2, indice obtido por hashT2,
          adicionar no fim
        */

        char c = veiculo.placa.charAt(0);

        No no = pesquisar(raiz, c);

        if(no != null)
        {
            //chamar no.t1.hashT1 pois hashT1 está dentro de t1
            int pos = no.t1.hashT1(veiculo.placa);
            if(no.t1.tabela[pos] == null)
            {
                no.t1.tabela[pos] = veiculo;
            }
            else
            {
                //chamar rehash com no.t1.
                pos = no.t1.rehashT1(veiculo.placa);
                if(no.t1.tabela[pos] == null)
                {
                    no.t1.tabela[pos] = veiculo;
                }
                else
                {
                    //chamar com no.t1.t2.hashT2
                    int posT2 = no.t1.t2.hashT2(veiculo.chassi);
                    Lista l = no.t1.t2.tabela[posT2];

                    //protecao
                    if(l == null)
                    {
                        l = new Lista();
                        l.inicio = l.fim = new CelulaLista();
                        no.t1.t2.tabela[posT2] = l;
                    }

                    CelulaLista nova = new CelulaLista();
                    nova.veiculo = veiculo;
                    nova.prox = null;

                    l.fim.prox = nova;
                    l.fim = nova;
                }
            }
           
        }
    }

    /* 
    mc O(1) A letra da placa está na raiz e a primeira posição 
    de T1 está livre ou então nao tem árvore

    pc O(k) inserir no fim nao custa nada, percorrer a estrutura 
    da doidona nao custa nada, pesquisa na ABB (se degenerada)
    k reprsentando numeros de nos
    */
}

class No {
    char letra;
    No esq, dir;
    T1 t1;
}

class Veiculo {
    String placa, modelo, chassi;
    String tipo; // carro ou moto
}

class CelulaLista {
    Veiculo veiculo;
    CelulaLista prox;
}

class Lista {
    CelulaLista inicio, fim;
}

class T2 {
    Lista[] tabela;

    int hashT2(String chassi) {
        // já implementado
    }
}

class T1 {
    Veiculo[] tabela;
    T2 t2;

    int hashT1(String placa) {
        // já implementado
    }

    int rehashT1(String placa) {
        // já implementado
    }
}
