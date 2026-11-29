#include <stdio.h>
#include <stdlib.h>
#include <stdbool.h>
#include <string.h>

//hash reserva

typedef struct 
Hash
{
    char **tabela; //array de string (principal + reserva)
    int m;  //tamanho da tabela (principal)
    int r;  //tamanho da reserva
    int nr; //qnt de elementos armazenados na reserva
} Hash;

void inicializar(Hash *h, int m, int r)
{
    h->m = m;
    h->r = r;
    h->nr = 0;
    //hash precisa ser do tamanho de m mais r (reserva)
    h->tabela = malloc((m + r) * sizeof(char *));

    for(int i = 0; i < m + r; i++)
    {
        h->tabela[i] = NULL;
    }
}

int hash(Hash *h, char chave[])
{
    //somar caracteres ascii
    int soma = 0;
    for(int i = 0; chave[i] != '\0'; i++)
    {
        soma = soma + chave[i];
    }

    //calcular hash
    return soma % h->m;
}

bool pesquisar(Hash *h, char chave[])
{
    int pos = hash(h, chave);
    //se estiver na area principal
    if( h->tabela[pos] != NULL && strcmp(h->tabela[pos], chave) == 0 )
    { return true; }
    //se estiver na reserva
    else
    {
        //comecar a partir da reserva
        //enquanto for menor que o tamanho do principal + qnt de numeros na reserva
        for(int i = h->m; i < ((h->m + h->nr)); i++)
        {
            if( strcmp(h->tabela[i], chave) == 0)
            {
                return true;
            }
        }
    }
    return false;
}

char *copia(char chave[])
{
    char *novo = malloc(strlen(chave) + 1); //+1 para o \0
    strcpy(novo, chave);
    return novo;
}

void inserir(Hash *h, char chave[])
{
    //valor duplicado
    if(pesquisar(h, chave))
    {
        printf("O valor e duplicado, Erro\n");
        return;
    }

    int pos = hash(h, chave);
    //caso area principal esteja livre
    if(h->tabela[pos] == NULL)
    {
        //ERRADO: h->tabela[pos] = chave; (nao copia texto, so endereco)
        h->tabela[pos] = copia(chave);
    }
    else
    {
        //caso haja espaco na reserva
        if(h->nr < h->r)
        {
            //h->tabela[h->m + h->nr] = chave;
            h->tabela[h->m + h->nr] = copia(chave);
            h->nr++;
        }
        else
        //nao coube no principal e nem na reserva
        {
            printf("O valor da reserva esta cheio, Erro\n");
        }
    }
}

int remover(Hash *h, char chave[])
{
    int pos = hash(h, chave);
    //checar area principal
    if(h->tabela[pos] != NULL && strcmp(h->tabela[pos], chave) == 0)
    {
        free(h->tabela[pos]);
        h->tabela[pos] = NULL;
        return 1;
    }
    else
    {
        //checar reserva
        for(int i = h->m; i < (h->m + h->nr); i++)
        {
            if(h->tabela[i] != NULL && strcmp(h->tabela[i], chave) == 0)
            {
                free(h->tabela[i]);
                //ajeitar buraco
                for(int j = i; j < (h->m + h->nr - 1); j++)
                {
                    h->tabela[j] = h->tabela[j+1];
                }
                h->tabela[h->m + h->nr - 1] = NULL;
                h->nr--;
                return 1;
            }
        }
    }
    return -1;
}

void mostrar(Hash *h)
{
    for(int i = 0; i < ((h->m + h->r)); i++)
    {
        printf("%d %s %s\n", i, 
                (i < h->m) ? "Principal" : "Reserva", 
                (h->tabela[i] == NULL) ? "-" : h->tabela[i]);
    }
}

void liberar(Hash *h)
{
    for(int i = 0; (i < h->m + h->r); i++)
    {
        free(h->tabela[i]);
    }
    free(h->tabela);
}

int main()
{
    Hash h;

    inicializar(&h, 11, 3);

    char op;
    char nome[50];

    while(scanf(" %c", &op) == 1)
    {
        if(op == 'I')
        {
            scanf("%49s", nome);
            inserir(&h, nome);
        }
        else if(op == 'R')
        {
            scanf("%49s", nome);
            int resp = remover(&h, nome);
            if(resp == -1){ printf("%s\n", "Erro"); }
        }
        else if(op == 'P')
        {
            scanf("%49s", nome);
            printf("%s\n", (pesquisar(&h, nome) ? "sim" : "nao") );
        }
        else if(op == 'M')
        {
            mostrar(&h);
        }
    }

    liberar(&h);
}


/*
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

bool pesquisar(Hash *h, char chave[])
{
    bool resp = false;
    int pos = hash(h, chave);

    if(h->tabela[pos] != NULL && strcmp(h->tabela[pos], chave) == 0)
    { resp = true; }
    else
    {
        pos = rehash(h, chave);
        if(h->tabela[pos] != NULL && strcmp(h->tabela[pos], chave) == 0))
        { resp = true; }
    }
    return resp;
}

void inserir(Hash *h, char chave[])
{
    //chave duplicada
    if(pesquisar(h, chave))
    { return; }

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
            scanf("%49s", nome);
            inserir(&h, nome);
        } 
        else if(l == 'M')
        {
            mostrar(&h);
        } 
        else if(l == 'P')
        {
            scanf("%49s", nome);
            printf("%s\n", (pesquisar(&h, nome) ? "SIM" : "NAO"));
        }
    
    }

    limpar(&h);
}
*/