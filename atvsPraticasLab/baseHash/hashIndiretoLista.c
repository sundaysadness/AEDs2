
#include <stdio.h>
#include <stdlib.h>

#define NULO -1

// Uma celula da lista
typedef struct Celula {
    int elemento;
    struct Celula *prox;
} Celula;

// Uma lista encadeada
typedef struct {
    Celula *primeiro;
    Celula *ultimo;
} Lista;

// A Hash guarda ponteiros para listas
typedef struct {
    Lista **tabela;
    int tamanho;
} HashLista;

// Cria uma celula
Celula* novaCelula(int elemento) {
    Celula *nova = malloc(sizeof(Celula));

    nova->elemento = elemento;
    nova->prox = NULL;

    return nova;
}

// Inicializa uma lista com celula sentinela
void inicializarLista(Lista *lista) {
    lista->primeiro = novaCelula(NULO);
    lista->ultimo = lista->primeiro;
}

// Pesquisa na lista
int pesquisarLista(Lista *lista, int elemento) {
    Celula *i = lista->primeiro->prox;

    while (i != NULL) {
        if (i->elemento == elemento) {
            return 1;
        }

        i = i->prox;
    }

    return 0;
}

// Insere no inicio da lista
void inserirInicio(Lista *lista, int elemento) {
    Celula *tmp = novaCelula(elemento);

    tmp->prox = lista->primeiro->prox;
    lista->primeiro->prox = tmp;

    if (lista->primeiro == lista->ultimo) {
        lista->ultimo = tmp;
    }
}

// Remove um elemento da lista
int removerLista(Lista *lista, int elemento) {
    Celula *anterior = lista->primeiro;
    Celula *atual = anterior->prox;

    while (atual != NULL && atual->elemento != elemento) {
        anterior = atual;
        atual = atual->prox;
    }

    if (atual == NULL) {
        return NULO;
    }

    int resp = atual->elemento;

    anterior->prox = atual->prox;

    if (atual == lista->ultimo) {
        lista->ultimo = anterior;
    }

    free(atual);

    return resp;
}

// Libera uma lista inteira
void finalizarLista(Lista *lista) {
    Celula *atual = lista->primeiro;

    while (atual != NULL) {
        Celula *prox = atual->prox;
        free(atual);
        atual = prox;
    }

    lista->primeiro = NULL;
    lista->ultimo = NULL;
}

// Inicializa a Hash
void inicializarHash(HashLista *h, int tamanho) {
    h->tamanho = tamanho;

    h->tabela = malloc(tamanho * sizeof(Lista*));

    for (int i = 0; i < tamanho; i++) {
        h->tabela[i] = malloc(sizeof(Lista));
        inicializarLista(h->tabela[i]);
    }
}

// Função hash
int funcaoHash(HashLista *h, int elemento) {
    return elemento % h->tamanho;
}

// Pesquisa na Hash
int pesquisar(HashLista *h, int elemento) {
    int pos = funcaoHash(h, elemento);

    return pesquisarLista(h->tabela[pos], elemento);
}

// Insere na lista correspondente
void inserir(HashLista *h, int elemento) {
    int pos = funcaoHash(h, elemento);

    inserirInicio(h->tabela[pos], elemento);
}

// Remove da Hash
int remover(HashLista *h, int elemento) {
    int pos = funcaoHash(h, elemento);

    return removerLista(h->tabela[pos], elemento);
}

// Mostra a Hash
void mostrar(HashLista *h) {
    for (int i = 0; i < h->tamanho; i++) {
        printf("[%d]: ", i);

        Celula *atual = h->tabela[i]->primeiro->prox;

        while (atual != NULL) {
            printf("%d ", atual->elemento);
            atual = atual->prox;
        }

        printf("\n");
    }
}

// Libera a Hash e todas as suas listas
void finalizarHash(HashLista *h) {
    for (int i = 0; i < h->tamanho; i++) {
        finalizarLista(h->tabela[i]);
        free(h->tabela[i]);
    }

    free(h->tabela);
    h->tabela = NULL;
}

int main() {
    HashLista h;

    inicializarHash(&h, 7);

    inserir(&h, 10);
    inserir(&h, 17);
    inserir(&h, 24);
    inserir(&h, 11);
    inserir(&h, 18);

    mostrar(&h);

    printf("\nPesquisa 17: %s\n",
           pesquisar(&h, 17) ? "Encontrado" : "Nao encontrado");

    remover(&h, 17);

    printf("\nDepois de remover 17:\n");
    mostrar(&h);

    finalizarHash(&h);

    return 0;
}
