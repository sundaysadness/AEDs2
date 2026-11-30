#include <stdio.h>
#include <stdbool.h>
#include <stdlib.h>

typedef struct
Aluno
{
    int matricula;
    char nome[50];
    int idade;
} Aluno;

typedef struct
Hash
{
    Aluno **tabela;
    int m;
    int r;
    int nr;
} Hash;

void inicializar(Hash *h, int m, int r)
{
    h->m = m;
    h->r = r;
    h->nr = 0;

    h->tabela = (Aluno**) malloc((m + r) * sizeof(Aluno*));

    for(int i = 0; i < (m + r); i++)
    {
        h->tabela[i] = NULL;
    }
}

int hash(Hash *h, int matricula)
{
    return (matricula) % h->m;
}

//é preciso checar se a posição não está vazia
bool pesquisar(Hash *h, int matricula)
{
    int pos = hash(h, matricula);
    if(h->tabela[pos] != NULL &&
        h->tabela[pos]->matricula == matricula)
    { return true; }
    else
    {
        for(int i = h->m; i < (h->m + h->nr); i++)
        {
            if(h->tabela[i] != NULL && 
               h->tabela[i]->matricula == matricula)
            { return true; }
        }
    }
    return false; 
}

void inserir(Hash *h, Aluno *a)
{
    //repetido
    if(pesquisar(h, a->matricula)){ free(a); return; }

    int pos = hash(h, a->matricula);
    if(h->tabela[pos] == NULL)
    { h->tabela[pos] = a; }
    else
    {
        if(h->nr < h->r)
        {
            h->tabela[h->m + h->nr] = a;
            h->nr++;
        }
        else
        {
            //nao fazer nada
            //liberar memoria alocada na main
            free(a);
        }
    }
}

void mostrar(Hash *h)
{
    for(int i = 0; i < (h->m + h->nr); i++)
    {
        if(h->tabela[i] != NULL)
        {
            printf("%d %d %s %d\n", i, 
                    h->tabela[i]->matricula, h->tabela[i]->nome, h->tabela[i]->idade);
        }   
        else
        {
            printf("%d %s\n", i, "-");
        }
    }
}

void limpar(Hash *h)
{
    for(int i = 0; i < (h->m + h->r); i++)
    {
        free(h->tabela[i]);
    }

    free(h->tabela);
}

int main()
{
    char L;
    
    Hash h;
    inicializar(&h, 13, 5);

    while(scanf(" %c", &L) == 1)
    {
        if(L == 'I')
        {
            Aluno *a = malloc(sizeof(Aluno));

            scanf("%d", &a->matricula);
            scanf("%49s", a->nome);
            scanf("%d", &a->idade);

            inserir(&h, a);
        }
        else if(L == 'P')
        {
            int d;

            scanf("%d", &d);

            printf("%s\n", (pesquisar(&h, d)) ? "SIM" : "NAO");
        }
        else if(L == 'M')
        {
            mostrar(&h);
        }
    }
    limpar(&h);        
}
    