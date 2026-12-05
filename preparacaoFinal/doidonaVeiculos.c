/* Enunciado
Uma concessionária armazena seus veículos em uma estrutura chamada Doidona, 
organizada da seguinte maneira:
1. Uma árvore binária de busca, organizada pela primeira letra da placa.
2. Cada nó da árvore possui uma tabela hash T1, que utiliza a placa como chave.
3. A T1 possui duas posições possíveis para cada veículo: a posição calculada por hashT1 
e a posição calculada por rehashT1.
4. Caso as duas posições estejam ocupadas, o veículo é armazenado em uma lista encadeada 
de uma tabela T2, cujo índice é calculado pelo chassi.
Diferentemente da questão anterior, agora você deverá implementar:
removerVeiculo, que recebe a placa e o chassi de um veículo e o remove da estrutura.

A função deve:
- Localizar o nó correspondente à primeira letra da placa na árvore.
- Verificar as duas posições possíveis da T1.
- Caso encontre o veículo na T1, removê-lo da tabela.
- Caso não encontre na T1, procurar na lista correspondente da T2.
- Se encontrar na lista, remover a célula, atualizar os ponteiros necessários e liberar a 
memória.
- Retornar true se removeu o veículo e false caso contrário.
Estruturas fornecidas
Considere que as estruturas e tabelas já foram inicializadas, que os índices calculados 
são válidos e que não existem placas duplicadas.
*/

#include <stdio.h>
#include <stdlib.h>
#include <string.h>

typedef struct {
    char placa[10];
    char modelo[50];
    char chassi[20];
    char tipo[10];
} Veiculo;

typedef struct CelulaLista {
    Veiculo *veiculo;
    struct CelulaLista *prox;
} CelulaLista;

typedef struct {
    CelulaLista *inicio; // célula cabeça
    CelulaLista *fim;    // última célula
} Lista;

typedef struct {
    Lista **tabela;
    int m;
} T2;

typedef struct {
    Veiculo **tabela;
    int m;
    T2 *t2;
} T1;

typedef struct No {
    char letra;
    struct No *esq;
    struct No *dir;
    T1 *t1;
} No;

typedef struct {
    No *raiz;
} Doidona;


//As seguintes funções já estão implementadas:
No *buscarNo(Doidona *d, char letra);

int T1_hashT1(T1 *t1, const char *placa);

int T1_rehashT1(T1 *t1, const char *placa);

int T2_hashT2(T2 *t2, const char *chassi);

//A função buscarNo retorna NULL caso a letra não exista na árvore.

//IMPLEMENTAR
bool removerVeiculo(Doidona *d, const char *placa, const char *chassi)
{
    char c = placa[0];

    No* arv = buscarNo(d, c);

    if(arv != NULL)
    {
        //procurar em T1
        int pos = T1_hashT1(arv->t1, placa);
        //realizar comparação somente se a posicao da tabela nao estiver vazia
        if( arv->t1->tabela[pos] != NULL && strcmp(arv->t1->tabela[pos]->placa, placa) == 0 )
        {
            //remover
            free(arv->t1->tabela[pos]);
            //colocar NULL na posição, depois de liberar memoria
            arv->t1->tabela[pos] = NULL;
            return true;
        }
        else
        {
            //procurar no rehash
            pos = T1_rehashT1(arv->t1, placa);
            //realizar comparação somente se a posicao da tabela nao estiver vazia
            if( arv->t1->tabela[pos] != NULL && strcmp(arv->t1->tabela[pos]->placa, placa) == 0 )
            {
                //remover
                free(arv->t1->tabela[pos]);
                //colocar NULL na posição, depois de liberar memoria
                arv->t1->tabela[pos] = NULL;
                return true;
            }
            else
            {
                pos = T2_hashT2(arv->t1->t2, chassi);
                //procurar na lista correspondende a T2
                Lista *lista = arv->t1->t2->tabela[pos];

                //criar celulas
                CelulaLista *anterior = lista->inicio;
                CelulaLista *atual = anterior->prox;

                while( atual != NULL)
                {
                    if(strcmp(atual->veiculo->placa, placa) == 0 &&
                        strcmp(atual->veiculo->chassi, chassi) == 0) 
                    {

                        anterior->prox = atual->prox;

                        if (lista->fim == atual) {
                            lista->fim = anterior;
                        }

                        free(atual->veiculo);
                        free(atual);

                        return true;
                    }

                    anterior = atual;
                    atual = atual->prox;
                }

        }
    }
    return false;
}

/*
    Depois de implementar, responda também:
    1. Qual é o custo no melhor caso?
    Raiz da árvore é a letra procurada e é a primeira achada na tabela hash O(1)

    2. Qual é o custo no pior caso?
    No pior caso o código vai até o ultimo else, entra no if e percorre a lista até o final 
    O(h + L)
    Se a árvore for balanceada, sua altura tende a ser O(log n). Se estiver degenerada, 
    pode chegar a O(n).

    3. O que representa h na complexidade da busca na árvore?
    altura, quatidade de nós por nivel

    4. O que representa L na complexidade da busca na lista?
    quantidade de veículos na lista consultada.

    5. O fato de a lista possuir um ponteiro fim altera o custo da remoção?
    nesse caso nao
    
*/