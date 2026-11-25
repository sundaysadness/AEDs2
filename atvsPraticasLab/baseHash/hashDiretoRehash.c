
#include <stdio.h>
#include <stdlib.h>

#define NULO -1

typedef struct {
    int *tabela;
    int m;
} Hash;

// Inicializa a tabela
void inicializar(Hash *h, int m) {
    h->m = m;
    h->tabela = malloc(m * sizeof(int));

    for (int i = 0; i < m; i++) {
        h->tabela[i] = NULO;
    }
}

// Primeira função hash
int funcaoHash(Hash *h, int elemento) {
    return elemento % h->m;
}

// Segunda tentativa
int rehash(Hash *h, int elemento) {
    return (elemento + 1) % h->m;
}

// Insere um elemento
int inserir(Hash *h, int elemento) {
    int resp = 0;

    if (elemento != NULO) {
        int pos = funcaoHash(h, elemento);

        if (h->tabela[pos] == NULO) {
            h->tabela[pos] = elemento;
            resp = 1;
        } else {
            pos = rehash(h, elemento);

            if (h->tabela[pos] == NULO) {
                h->tabela[pos] = elemento;
                resp = 1;
            }
        }
    }

    return resp;
}

// Pesquisa um elemento
int pesquisar(Hash *h, int elemento) {
    int resp = 0;
    int pos = funcaoHash(h, elemento);

    if (h->tabela[pos] == elemento) {
        resp = 1;
    } else if (h->tabela[pos] != NULO) {
        pos = rehash(h, elemento);

        if (h->tabela[pos] == elemento) {
            resp = 1;
        }
    }

    return resp;
}

// Mostra a tabela
void mostrar(Hash *h) {
    for (int i = 0; i < h->m; i++) {
        printf("[%d] = %d\n", i, h->tabela[i]);
    }
}

// Libera a memória
void finalizar(Hash *h) {
    free(h->tabela);
    h->tabela = NULL;
}

int main() {
    Hash h;

    inicializar(&h, 13);

    inserir(&h, 25);
    inserir(&h, 15);
    inserir(&h, 35);
    inserir(&h, 45);

    mostrar(&h);

    printf("Pesquisa 35: %s\n",
           pesquisar(&h, 35) ? "Encontrado" : "Nao encontrado");

    finalizar(&h);

    return 0;
}
