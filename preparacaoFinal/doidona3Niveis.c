//codigo já existente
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
    Veiculo veiculo;
    struct CelulaLista *prox;
} CelulaLista;

typedef struct {
    CelulaLista *inicio; // Celula cabeça
    CelulaLista *fim;
} Lista;

typedef struct T2 {
    Lista **tabela;
    int m;

    int hashT2(const char *chassi);
} T2;

typedef struct T1 {
    Veiculo **tabela;
    int m;
    T2 *t2;

    int hashT1(const char *placa);
    int rehashT1(const char *placa);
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

//metodos auxiliares

//Esse método localiza o nó correspondente ou cria um novo nó, caso ele ainda não exista. Também garante que o T1 desse nó esteja inicializado.
No *obterNo(Doidona *d, char letra);

int T1_hashT1(T1 *t1, const char *placa);
int T1_rehashT1(T1 *t1, const char *placa);
int T2_hashT2(T2 *t2, const char *chassi);

//IMPLEMENTAR   
void inserirVeiculo(Doidona *d, Veiculo veiculo)
{
    //ERRADO - veiculo nao é ponteiro (*)
    //char c = veiculo->placa[0];
    char c = veiculo.placa[0];

    //ERRADO - obterNo retorna No*
    //No arv = obterNo(d, c);
    No *arv = obterNo(d, c);

    //calculo do indice inicial
    int indiceT1 = T1_hashT1(arv->t1, veiculo.placa);
    //inserir se a posicao estiver vazia
    if(arv->t1->tabela[indiceT1] == NULL)
    {
        //ERRADO - tabela guarda Veiculo*, precisamos do endereço de um veiculo
        //arv->t1->tabela[indiceT1] = veiculo;
        arv->t1->tabela[indiceT1] = malloc(sizeof(Veiculo));
        *(arv->t1->tabela[indiceT1]) = veiculo;
    }
    else
    {
        //faze rehash 
        indiceT1 = T1_rehashT1(arv->t1, veiculo.placa);
        //tentar posicao com rehash
        if(arv->t1->tabela[indiceT1] == NULL)
        {
            arv->t1->tabela[indiceT1] = malloc(sizeof(Veiculo));
            *(arv->t1->tabela[indiceT1]) = veiculo;
        }
        else
        {
            //encaminhar para T2
            int indiceT2 = T2_hashT2(arv->t1->t2, veiculo.chassi);
            //repare na diferença entre LISTA e CELULA DA LISTA
            //posicao de T2 que corresponde a lista encadeada correta
            Lista *lista = arv->t1->t2->tabela[indiceT2];
            //criar nova celula
            CelulaLista *nova = malloc(sizeof(CelulaLista));
            nova->veiculo = veiculo;
            nova->prox = NULL;
            //inserir veiculo no final da lista
            lista->fim->prox = nova;
            lista->fim = nova;
        }

    }
}

//COMPLEXIDADE
/*
Melhor caso: a letra já está na árvore e a posição calculada pelo hash principal está vazia.
O acesso à árvore depende de sua altura, e a inserção na tabela é constante.

Pior caso: precisamos percorrer a árvore, encontrar as duas posições da T1 ocupadas e 
inserir na lista da T2. O custo adicional depende do que a operação exige na lista — 
como inseríamos no final com ponteiro fim, essa inserção era O(1).
*/

