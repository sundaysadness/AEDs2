/**
 * Arvore Alvinegra (traducao de Java para C)
 * Baseado no codigo de Max do Val Machado.
 *
 * Convencao de cor (igual ao Java): true = vermelho/"(p)", false = branco/"(b)"
 * Compilar: gcc -Wall -o alvinegra alvinegra.c
 */
#include <stdio.h>
#include <stdlib.h>
#include <stdbool.h>

/* ------------------------------ NoAN ------------------------------ */
typedef struct NoAN {
    bool cor;
    int elemento;
    struct NoAN *esq, *dir;
} NoAN;

NoAN *novoNoAN(int elemento, bool cor) {
    NoAN *no = (NoAN *) malloc(sizeof(NoAN));
    no->cor = cor;
    no->elemento = elemento;
    no->esq = NULL;
    no->dir = NULL;
    return no;
}

/* ---------------------------- Alvinegra ---------------------------- */
typedef struct Alvinegra {
    NoAN *raiz;
} Alvinegra;

Alvinegra *novaAlvinegra() {
    Alvinegra *a = (Alvinegra *) malloc(sizeof(Alvinegra));
    a->raiz = NULL;
    return a;
}

/* ---------- Pesquisa ---------- */
static bool pesquisarRec(int elemento, NoAN *i) {
    bool resp;
    if (i == NULL) {
        resp = false;
    } else if (elemento == i->elemento) {
        resp = true;
    } else if (elemento < i->elemento) {
        resp = pesquisarRec(elemento, i->esq);
    } else {
        resp = pesquisarRec(elemento, i->dir);
    }
    return resp;
}

bool pesquisar(Alvinegra *a, int elemento) {
    return pesquisarRec(elemento, a->raiz);
}

/* ---------- Caminhamentos ---------- */
static void caminharCentralRec(NoAN *i) {
    if (i != NULL) {
        caminharCentralRec(i->esq);
        printf("%d%s", i->elemento, i->cor ? "(p) " : "(b) ");
        caminharCentralRec(i->dir);
    }
}

void caminharCentral(Alvinegra *a) {
    printf("[ ");
    caminharCentralRec(a->raiz);
    printf("]\n");
}

static void caminharPreRec(NoAN *i) {
    if (i != NULL) {
        printf("%d%s", i->elemento, i->cor ? "(p) " : "(b) ");
        caminharPreRec(i->esq);
        caminharPreRec(i->dir);
    }
}

void caminharPre(Alvinegra *a) {
    printf("[ ");
    caminharPreRec(a->raiz);
    printf("]\n");
}

static void caminharPosRec(NoAN *i) {
    if (i != NULL) {
        caminharPosRec(i->esq);
        caminharPosRec(i->dir);
        printf("%d%s", i->elemento, i->cor ? "(p) " : "(b) ");
    }
}

void caminharPos(Alvinegra *a) {
    printf("[ ");
    caminharPosRec(a->raiz);
    printf("]\n");
}

/* ---------- Rotacoes ---------- */
static NoAN *rotacaoDir(NoAN *no) {
    printf("Rotacao DIR(%d)\n", no->elemento);
    NoAN *noEsq = no->esq;
    NoAN *noEsqDir = noEsq->dir;

    noEsq->dir = no;
    no->esq = noEsqDir;

    return noEsq;
}

static NoAN *rotacaoEsq(NoAN *no) {
    printf("Rotacao ESQ(%d)\n", no->elemento);
    NoAN *noDir = no->dir;
    NoAN *noDirEsq = noDir->esq;

    noDir->esq = no;
    no->dir = noDirEsq;

    return noDir;
}

static NoAN *rotacaoDirEsq(NoAN *no) {
    no->dir = rotacaoDir(no->dir);
    return rotacaoEsq(no);
}

static NoAN *rotacaoEsqDir(NoAN *no) {
    no->esq = rotacaoEsq(no->esq);
    return rotacaoDir(no);
}

/* ---------- Balanceamento ---------- */
static void balancear(Alvinegra *a, NoAN *bisavo, NoAN *avo, NoAN *pai, NoAN *i) {
    /* Se o pai tambem e vermelho (cor == true), reequilibrar rotacionando o avo */
    if (pai->cor == true) {
        /* 4 tipos de reequilibrios e acoplamento */
        if (pai->elemento > avo->elemento) { /* rotacao a esquerda ou direita-esquerda */
            if (i->elemento > pai->elemento) {
                avo = rotacaoEsq(avo);
            } else {
                avo = rotacaoDirEsq(avo);
            }
        } else { /* rotacao a direita ou esquerda-direita */
            if (i->elemento < pai->elemento) {
                avo = rotacaoDir(avo);
            } else {
                avo = rotacaoEsqDir(avo);
            }
        }
        if (bisavo == NULL) {
            a->raiz = avo;
        } else if (avo->elemento < bisavo->elemento) {
            bisavo->esq = avo;
        } else {
            bisavo->dir = avo;
        }
        /* reestabelecer as cores apos a rotacao */
        avo->cor = false;
        avo->esq->cor = avo->dir->cor = true;
        printf("Reestabeler cores: avo(%d->branco) e avo.esq / avo.dir(%d,%d-> pretos)\n",
               avo->elemento, avo->esq->elemento, avo->dir->elemento);
    }
}

/* ---------- Insercao ---------- */
/* Retorna 0 em sucesso e -1 se o elemento for repetido (substitui a Exception do Java) */
static int inserirRec(Alvinegra *a, int elemento, NoAN *bisavo, NoAN *avo, NoAN *pai, NoAN *i) {
    if (i == NULL) {
        if (elemento < pai->elemento) {
            i = pai->esq = novoNoAN(elemento, true);
        } else {
            i = pai->dir = novoNoAN(elemento, true);
        }
        if (pai->cor == true) {
            balancear(a, bisavo, avo, pai, i);
        }
    } else {
        /* Achou um 4-no: eh preciso fragmenta-lo e reequilibrar a arvore */
        if (i->esq != NULL && i->dir != NULL && i->esq->cor == true && i->dir->cor == true) {
            i->cor = true;
            i->esq->cor = i->dir->cor = false;
            if (i == a->raiz) {
                i->cor = false;
            } else if (pai->cor == true) {
                balancear(a, bisavo, avo, pai, i);
            }
        }
        if (elemento < i->elemento) {
            return inserirRec(a, elemento, avo, pai, i, i->esq);
        } else if (elemento > i->elemento) {
            return inserirRec(a, elemento, avo, pai, i, i->dir);
        } else {
            return -1; /* elemento repetido */
        }
    }
    return 0;
}

int inserir(Alvinegra *a, int elemento) {
    int resp = 0;
    NoAN *raiz = a->raiz;

    /* Se a arvore estiver vazia */
    if (raiz == NULL) {
        a->raiz = novoNoAN(elemento, false);
        printf("Antes, zero elementos. Agora, raiz(%d).\n", a->raiz->elemento);

    /* Senao, se a arvore tiver um elemento */
    } else if (raiz->esq == NULL && raiz->dir == NULL) {
        if (elemento < raiz->elemento) {
            raiz->esq = novoNoAN(elemento, false);
            printf("Antes, um elemento. Agora, raiz(%d) e esq(%d).\n", raiz->elemento, raiz->esq->elemento);
        } else {
            raiz->dir = novoNoAN(elemento, false);
            printf("Antes, um elemento. Agora, raiz(%d) e dir(%d).\n", raiz->elemento, raiz->dir->elemento);
        }

    /* Senao, se a arvore tiver dois elementos (raiz e dir) */
    } else if (raiz->esq == NULL) {
        if (elemento < raiz->elemento) {
            raiz->esq = novoNoAN(elemento, false);
            printf("Antes, dois elementos(A). Agora, raiz(%d), esq (%d) e dir(%d).\n",
                   raiz->elemento, raiz->esq->elemento, raiz->dir->elemento);

        } else if (elemento < raiz->dir->elemento) {
            raiz->esq = novoNoAN(raiz->elemento, false);
            raiz->elemento = elemento;
            printf("Antes, dois elementos(B). Agora, raiz(%d), esq (%d) e dir(%d).\n",
                   raiz->elemento, raiz->esq->elemento, raiz->dir->elemento);

        } else {
            raiz->esq = novoNoAN(raiz->elemento, false);
            raiz->elemento = raiz->dir->elemento;
            raiz->dir->elemento = elemento;
            printf("Antes, dois elementos(C). Agora, raiz(%d), esq (%d) e dir(%d).\n",
                   raiz->elemento, raiz->esq->elemento, raiz->dir->elemento);
        }
        raiz->esq->cor = raiz->dir->cor = false;

    /* Senao, se a arvore tiver dois elementos (raiz e esq) */
    } else if (raiz->dir == NULL) {
        if (elemento > raiz->elemento) {
            raiz->dir = novoNoAN(elemento, false);
            printf("Antes, dois elementos(D). Agora, raiz(%d), esq (%d) e dir(%d).\n",
                   raiz->elemento, raiz->esq->elemento, raiz->dir->elemento);

        } else if (elemento > raiz->esq->elemento) {
            raiz->dir = novoNoAN(raiz->elemento, false);
            raiz->elemento = elemento;
            printf("Antes, dois elementos(E). Agora, raiz(%d), esq (%d) e dir(%d).\n",
                   raiz->elemento, raiz->esq->elemento, raiz->dir->elemento);

        } else {
            raiz->dir = novoNoAN(raiz->elemento, false);
            raiz->elemento = raiz->esq->elemento;
            raiz->esq->elemento = elemento;
            printf("Antes, dois elementos(F). Agora, raiz(%d), esq (%d) e dir(%d).\n",
                   raiz->elemento, raiz->esq->elemento, raiz->dir->elemento);
        }
        raiz->esq->cor = raiz->dir->cor = false;

    /* Senao, a arvore tem tres ou mais elementos */
    } else {
        printf("Arvore com tres ou mais elementos...\n");
        resp = inserirRec(a, elemento, NULL, NULL, NULL, a->raiz);
        if (resp == -1) {
            printf("Erro inserir (elemento repetido)!\n");
        }
    }
    a->raiz->cor = false;
    return resp;
}

/* ---------- Liberacao de memoria ---------- */
static void liberarRec(NoAN *i) {
    if (i != NULL) {
        liberarRec(i->esq);
        liberarRec(i->dir);
        free(i);
    }
}

void liberar(Alvinegra *a) {
    liberarRec(a->raiz);
    free(a);
}

/* ------------------------------ Main ------------------------------ */
int main() {
    Alvinegra *a = novaAlvinegra();
    int valores[] = {4, 35, 10, 13, 3, 30, 15, 12, 7, 40, 20};
    int n = sizeof(valores) / sizeof(valores[0]);

    for (int k = 0; k < n; k++) {
        printf("\n--- Inserindo %d ---\n", valores[k]);
        inserir(a, valores[k]);
    }

    printf("\nCentral: ");
    caminharCentral(a);
    printf("Pre:     ");
    caminharPre(a);
    printf("Pos:     ");
    caminharPos(a);

    printf("\nPesquisar 15: %s\n", pesquisar(a, 15) ? "true" : "false");
    printf("Pesquisar 99: %s\n", pesquisar(a, 99) ? "true" : "false");

    liberar(a);
    return 0;
}