#include <stdio.h>
#include <stdlib.h>
#include <stdbool.h>
#include <string.h>

//hash rehash

typedef struct
Hash
{
    char **tabela;
    int m;
} Hash;

void inicializar(Hash *h, int m)
{
    h->m = m;

    h->tabela = malloc(m * sizeof(char *));

    for(int i = 0; i < m; i++)
    {
        h->tabela[i] = NULL;
    }
}

int hash(Hash *h, char chave[])
{
    int soma = 0;
    for(int i = 0; chave[i] != '\0'; i++)
    { soma = soma + chave[i]; }

    return soma % h->m;
}

int rehash(Hash *h, char chave[])
{
    int soma = 0;
    for(int i = 0; chave[i] != '\0'; i++)
    { soma = soma + chave[i]; }

    return (soma + 1) % h->m;
}

char *copia(char chave[])
{
    char *resp = malloc(strlen(chave) + 1);
    strcpy(resp, chave);
    return resp;
}

void inserir(Hash *h, char chave[])
{
    int pos = hash(h, chave);

    if(h->tabela[pos] == NULL)
    { h->tabela[pos] = copia(chave); }
    else
    {
        pos = rehash(h, chave);
        if(h->tabela[pos] == NULL)
        { h->tabela[pos] = copia(chave); }
        else
        {
            //nao inserir
        }
    }
}

bool pesquisar(Hash *h, char chave[])
{
    bool resp = false;
    int pos = hash(h, chave);

    if(h->tabela[pos] != NULL && strcmp(h->tabela[pos], chave) == 0)
    { resp = true; }
    else
    {
        pos = rehash(h, chave);
        if(h->tabela[pos] != NULL && strcmp(h->tabela[pos], chave) == 0)
        { resp = true; }
    }
    return resp;
}

void mostrar(Hash *h)
{
    for(int i = 0; i < h->m; i++)
    {
        printf("%d %s\n", i, 
                        (h->tabela[i] != NULL) ? h->tabela[i] : "-");
    }
}

void limpar(Hash *h)
{
    for(int i = 0; i < h->m; i++)
    {
        free(h->tabela[i]);
    }
    free(h->tabela);
}

int main()
{
    Hash h;

    inicializar(&h, 11);

    char l;
    char nome[50];

    while(scanf(" %c", &l) == 1)
    {
        if(l == 'I')
        {
            scanf("%49s", &nome);
            inserir(&h, nome);
        } 
        else if(l == 'M')
        {
            mostrar(&h);
        } 
        else if(l == 'P')
        {
            scanf("%49s", &nome);
            printf("%s\n", (pesquisar(&h, nome) ? "SIM" : "NAO"));
        }
    
    }
}