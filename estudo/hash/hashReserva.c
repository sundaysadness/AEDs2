#include <stdio.h>
#include <stdlib.h>
#include <stdbool.h>
#include <string.h>

typedef struct 
TabelaHashReserva
{
    char **tabela; //array de string (principal + reserva)
    int m;  //tamanho da tabela (principal)
    int r;  //tamanho da reserva
    int nr; //qnt de elementos armazenados na reserva
} TabelaHashReserva;

void inicializar(TabelaHashReserva *h, int m, int r)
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

int hash(TabelaHashReserva *h, char chave[])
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

/*
bool isLivre(TabelaHashReserva *h, int pos)
{
    if(h->tabela[pos] == NULL){ return true; }
    else{ return false; }
}
*/

char *copia(char chave[])
{
    char *novo = malloc(strlen(chave) + 1); //+1 para o \0
    strcpy(novo, chave);
    return novo;
}

void inserir(TabelaHashReserva *h, char chave[])
{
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
        //nao coube no principal e nem na reserva
    }
}

bool pesquisar(TabelaHashReserva *h, char chave[])
{
    bool resp = false;
    int pos = hash(h, chave);
    //se estiver na area principal
    if( h->tabela[pos] != NULL && strcmp(h->tabela[pos], chave) == 0 )
    { resp = true; }
    //se estiver na reserva
    else
    {
        bool c = true;
        //comecar a partir da reserva
        //enquanto for menor que o tamanho do principal + qnt de numeros na reserva
        for(int i = h->m; i < ((h->m + h->nr)) && c; i++)
        {
            if( strcmp(h->tabela[i], chave) == 0)
            {
                resp = true;
                c = false;
            }
        }
    }
    return resp;
}

void remover(TabelaHashReserva *h, char chave[])
{
    int pos = hash(h, chave);
    //checar area principal
    if(h->tabela[pos] != NULL && strcmp(h->tabela[pos], chave) == 0)
    {
        free(h->tabela[pos]);
        h->tabela[pos] = NULL;
    }
    else
    {
        //checar reserva
        for(int i = h->m; i < (h->m + h->nr); i++)
        {
            if( strcmp(h->tabela[pos], chave) == 0)
            {
                free(h->tabela[pos]);
                //ajeitar buraco
                for(int j = i; j < (h->m + h->nr - 1); j++)
                {
                    h->tabela[j] = h->tabela[j+1];
                }
                h->tabela[h->m + h->nr - 1] = NULL;
                h->nr--;
            }
        }
    }
}

void mostrar(TabelaHashReserva *h)
{
    for(int i = 0; i < ((h->m + h->r)); i++)
    {
        printf("%d %s %s\n", i, 
                (i < h->m) ? "Principal" : "Reserva", 
                (h->tabela[i] == NULL) ? "-" : h->tabela[i]);
    }
}

void liberar(TabelaHashReserva *h)
{
    for(int i = 0; (i < h->m + h->r); i++)
    {
        free(h->tabela[i]);
    }
    free(h->tabela);
}

int main()
{
    TabelaHashReserva h;

    inicializar(&h, 11, 3);

    char op;
    char nome[50];

    while(scanf(" %c", &op) == 1)
    {
        if(op == 'I')
        {
            scanf("%s", nome);
            inserir(&h, nome);
        }
        else if(op == 'R')
        {
            scanf("%s", nome);
            remover(&h, nome);
        }
        else if(op == 'P')
        {
            scanf("%s", nome);
            printf("%s\n", (pesquisar(&h, nome) ? "SIM" : "NAO") );
        }
        else if(op == 'M')
        {
            mostrar(&h);
        }
    }

    liberar(&h);
}