
#include <stdio.h>
#include <stdlib.h>

#define NULO -1

typedef struct {
    int *tabela;
    int m1;
    int m2;
    int m;
    int reserva;
} HashReserva;

void inicializar(HashReserva *h, int m1, int m2) {
    h->m1 = m1;
    h->m2 = m2;
    h->m = m1 + m2;
    h->reserva = 0;

    h->tabela = malloc(h->m * sizeof(int));

    for (int i = 0; i < h->m; i++) {
        h->tabela[i] = NULO;
    }
}

int funcaoHash(HashReserva *h, int elemento) {
    return elemento % h->m1;
}

int inserir(HashReserva *h, int elemento) {
    int resp = 0;

    if (elemento != NULO) {
        int pos = funcaoHash(h, elemento);

        if (h->tabela[pos] == NULO) {
            h->tabela[pos] = elemento;
            resp = 1;
        } else if (h->reserva < h->m2) {
            h->tabela[h->m1 + h->reserva] = elemento;
            h->reserva++;
            resp = 1;
        }
    }

    return resp;
}

int pesquisar(HashReserva *h, int elemento) {
    int resp = 0;
    int pos = funcaoHash(h, elemento);

    if (h->tabela[pos] == elemento) {
        resp = 1;
    } else if (h->tabela[pos] != NULO) {
        for (int i = 0; i < h->reserva; i++) {
            if (h->tabela[h->m1 + i] == elemento) {
                resp = 1;
                break;
            }
        }
    }

    return resp;
}

void mostrar(HashReserva *h) {
    printf("Area principal:\n");

    for (int i = 0; i < h->m1; i++) {
        printf("[%d] = %d\n", i, h->tabela[i]);
    }

    printf("\nArea de reserva:\n");

    for (int i = 0; i < h->m2; i++) {
        printf("[%d] = %d\n",
               h->m1 + i,
               h->tabela[h->m1 + i]);
    }
}

void finalizar(HashReserva *h) {
    free(h->tabela);
    h->tabela = NULL;
}

int main() {
    HashReserva h;

    inicializar(&h, 13, 7);

    inserir(&h, 25);
    inserir(&h, 15);
    inserir(&h, 35);
    inserir(&h, 45);

    mostrar(&h);

    printf("\nPesquisa 35: %s\n",
           pesquisar(&h, 35) ? "Encontrado" : "Nao encontrado");

    finalizar(&h);

    return 0;
}
