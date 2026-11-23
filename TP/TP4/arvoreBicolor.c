#include <stdio.h>
#include <string.h>
#include <stdbool.h>
#include <stdlib.h>

// <<struct>> Data
typedef
struct Data
{
    int ano;
    int mes;
    int dia;
}
Data;

// <<struct>> Veiculo
typedef 
struct Veiculo
{
    int    id;
    char   marca[40];
    char   modelo[40];
    int    ano;
    char   categoria[40];
    char   combustivel[2][20];
    int    cilindros;
    double cilindrada;
    char   transmissao[40];
    char   tracao[40];
    double consumoCidade;
    double consumoEstrada;
    double co2;
    bool   turbo;
    Data   dataRegistro;
}
Veiculo;

// <<functions>> DataFunctions
Data parseData(char* s)
{
    Data d;
    int ano, mes, dia;
    //sscanf para extrair e formatar a data da string
    sscanf(s, "%d-%d-%d", &ano, &mes, &dia);
    d.dia = dia;
    d.mes = mes;
    d.ano = ano;
    return (d);
} //end parseData

void formatData(Data d, char* buffer)
{
    //sprintf formata o texto e guarda no buffer
    sprintf(buffer, "%02d/%02d/%04d", d.dia, d.mes, d.ano);
} //end formatData

// <<functions>> VeiculoFunctions
Veiculo* parseVeiculo(char* s)
{
    //malloc devolve ponteiro, por isso o * em Veiculo
    Veiculo* v = malloc(sizeof(Veiculo));
    //strtok percorre s ate encontrar a primeira virgula, p guarda a posicao do pedaco "retirado"
    char* p = strtok(s, ",");
    //usado -> por ser ponteiro para struct
    //atoi para fazer conversao para o tipo respectivo
    v->id = atoi(p);
    p = strtok(NULL, ",");
    //strcpy usado para tipos string
    strcpy(v->marca, p);
    p = strtok(NULL, ",");
    strcpy(v->modelo, p);
    p = strtok(NULL, ",");
    v->ano = atoi(p);
    p = strtok(NULL, ",");
    strcpy(v->categoria, p);
    //lidar com combustivel sendo multivalorado
    p = strtok(NULL, ",");
    //cria um ponteiro que procura o ; no pedaco da string pra reposicionar com ;
    char* delimitador = strchr(p, ';');
    //se achou ; (entao tem 2 combustiveis)
    if(delimitador != NULL) 
    { 
        //posicionar \0 para quebrar essa parte da string em 2
        *delimitador = '\0';
        //copia a string pro array combustivel
        strcpy(v->combustivel[0], p);
        //resto da string quebrada esta logo depois do delimitador, entao somar 1 leva pra ela
        strcpy(v->combustivel[1], delimitador+1);
    }
    else
    {
        //caso que so existe 1 combustivel
        strcpy(v->combustivel[0], p);
        //caso haja apenas 1 combustivel, limpar lixo de memoria deixado no segundo slot
        v->combustivel[1][0] = '\0'; 
    }

    p = strtok(NULL, ",");
    v->cilindros = atoi(p);
    p = strtok(NULL, ",");
    v->cilindrada = atof(p);
    p = strtok(NULL, ",");
    strcpy(v->transmissao, p);
    p = strtok(NULL, ",");
    strcpy(v->tracao, p);
    p = strtok(NULL, ",");
    v->consumoCidade = atof(p);
    p = strtok(NULL, ",");
    v->consumoEstrada = atof(p);
    p = strtok(NULL, ",");
    v->co2 = atof(p);
    p = strtok(NULL, ",");
    //strcmp: se as duas strings forem iguais retorna 0
    //0 == 0? fica true, retorna 1
    v->turbo = (strcmp(p, "true") == 0);
    p = strtok(NULL, ",");
    v->dataRegistro = parseData(p);

    return v;
} //end parseVeiculos

//funcao para formatar o combustivel, colocar "," no lugar de ";"
void formatCombustivel(Veiculo v, char* c)
{
    //pega/copia o primeiro combustivel
    strcpy(c, v.combustivel[0]);
    //se houver outro combustivel (segunda linha != de \0), vai juntar com o primeiro
    if(v.combustivel[1][0] != '\0')
    {
        //concate com o que ja existia 
        strcat(c, ",");
        strcat(c, v.combustivel[1]);
    }
} //end formatCombustivel

void formatVeiculo(Veiculo v, char* buffer)
{
    //buffer temporario
    char dataFormatada[15];
    //passar dataRegistro e buffer para formatacao de datas
    formatData(v.dataRegistro, dataFormatada);
    //outro buffer para receber o combustivel formatado com ,
    char combustivelFormatado[50]; 
    //passar v e buffer para formatacao do combustivel
    formatCombustivel(v, combustivelFormatado);
    //%s para tipo bool, uso do operador ternário "?" para, se v.turbo for 1, escrever true, caso contrario, false
    sprintf(buffer, "[%d ## %s ## %s ## %d ## %s ## [%s] ## %d ## %.1f ## %s ## %s ## %.2f ## %.2f ## %.1f ## %s ## %s]", 
            v.id, v.marca, v.modelo, v.ano, v.categoria, combustivelFormatado, v.cilindros, 
            v.cilindrada, v.transmissao, v.tracao, v.consumoCidade, v.consumoEstrada, v.co2, 
            v.turbo ? "true" : "false", dataFormatada);
} //end formatVeiculo

// <<functions>> LeitorCsvFunctions
Veiculo* lerCsv(char* arquivo, int* n)
{
    //variavel para contagem
    int c = 0;
    //ler o arquivo uma primeira vez para contar quantidade de linhas
    //abrir arquivo
    FILE *arqContagem = fopen(arquivo, "r");
    char linha[300];
    //desconsiderar primeira linha (cabecalho)
    fgets(linha, sizeof(linha), arqContagem); 
    //ler enquanto tiver linha
    while((fgets(linha, sizeof(linha), arqContagem) != NULL))
    { 
        c++; 
    }
    //fechar arquivo
    fclose(arqContagem);
    //atualizar n
    *n = c;

    int i = 0;
    //reabrindo a leitura do arquivo de seu comeco
    FILE *arqLeitura = fopen(arquivo, "r");
    //criar array com quantidade correta de veiculos
    Veiculo* veiculos = malloc(c * sizeof(Veiculo));
    //desconsiderar primeira linha (cabecalho)
    fgets(linha, sizeof(linha), arqLeitura); 
    //ler linha do arquivo
    while((fgets(linha, sizeof(linha), arqLeitura) != NULL))
    {
        //passar para parseVeiculo colocando em cada posicao do vetor veiculos 
        veiculos[i] = *parseVeiculo(linha);
        i++;
    }
    //fechar arquivo
    fclose(arqLeitura);
    
    //retornar array
    return veiculos;
} //end lerCsv

// <<struct>> No
typedef
struct No
{
    Veiculo elemento;
    bool cor;           //false = preto, true = vermelho
    struct No* esq;
    struct No* dir;
} 
No; 

No* novoNo(Veiculo x, bool cor)
{
    No* novo = malloc(sizeof(No));
    novo->cor = cor;
    novo->elemento = x;
    novo->esq = NULL;
    novo->dir = NULL;
    return novo;
} //end novoNo

// <<struct>> Alvinegra 
typedef 
struct Alvinegra 
{
    No *raiz;
} Alvinegra;

Alvinegra *novaAlvinegra() 
{
    Alvinegra *a = malloc(sizeof(Alvinegra));
    a->raiz = NULL;
    return a;
}

//metodo para auxiliar comparacao 
int compare(Veiculo a, Veiculo b)
{
    return strcmp(a.modelo, b.modelo);
}

//pesquisar recursivo
bool pesquisar(char x[], No* i)
{
    bool resp;
    if(i == NULL){ resp = false; }
    else 
    {
        int cmp = strcmp(x, i->elemento.modelo);
        if(cmp == 0){ resp = true; }
        else if(cmp < 0){ printf("esq "); resp = pesquisar(x, i->esq); }
        else { printf("dir "); resp = pesquisar(x, i->dir); }
    }
    return resp;
} //end pesquisarRec

//caminhar em ordem recursivo
void caminharEn(No* i)
{
    if(i != NULL)
    {
        caminharEn(i->esq);
        //usar format veiculo
        char buffer[300];
        formatVeiculo(i->elemento, buffer);
        printf("%s\n", buffer);
        caminharEn(i->dir);
    }
} //end caminharEn

No *rotacaoDir(No *no) 
{
    No *noEsq = no->esq;
    No *noEsqDir = noEsq->dir;
    noEsq->dir = no;
    no->esq = noEsqDir;
    return noEsq;
}

No *rotacaoEsq(No *no) 
{
    No *noDir = no->dir;
    No *noDirEsq = noDir->esq;
    noDir->esq = no;
    no->dir = noDirEsq;
    return noDir;
}

No *rotacaoDirEsq(No *no) {
    no->dir = rotacaoDir(no->dir);
    return rotacaoEsq(no);
}

No *rotacaoEsqDir(No *no) {
    no->esq = rotacaoEsq(no->esq);
    return rotacaoDir(no);
}

void balancear(Alvinegra *a, No *bisavo, No *avo, No *pai, No *i) 
{
    //se o pai tambem e vermelho (cor == true), reequilibrar rotacionando o avo 
    if(pai->cor == true) 
    {
        if(compare(pai->elemento, avo->elemento) > 0) 
        {   //rotacao a esquerda ou direita-esquerda 
            if(compare(i->elemento, pai->elemento) > 0) 
            {
                avo = rotacaoEsq(avo);
            } else 
            {
                avo = rotacaoDirEsq(avo);
            }
        } else 
        {   //rotacao a direita ou esquerda-direita 
            if(compare(i->elemento, pai->elemento) < 0) 
            {
                avo = rotacaoDir(avo);
            } else 
            {
                avo = rotacaoEsqDir(avo);
            }
        }
        if(bisavo == NULL) 
        {
            a->raiz = avo;
        } else if(compare(avo->elemento, bisavo->elemento) < 0) 
        {
            bisavo->esq = avo;
        } else 
        {
            bisavo->dir = avo;
        }
        //reestabelecer as cores apos a rotacao
        avo->cor = false;
        avo->esq->cor = avo->dir->cor = true;
    }
}

//inserir recursivo
void inserirRec(Alvinegra *a, Veiculo x, No *bisavo, No *avo, No *pai, No *i) 
{
    if(i == NULL) 
    {
        if(compare(x, pai->elemento) < 0) 
        {
            i = pai->esq = novoNo(x, true);
        } 
        else 
        {
            i = pai->dir = novoNo(x, true);
        }
        if(pai->cor == true) 
        {
            balancear(a, bisavo, avo, pai, i);
        }
    } 
    else 
    {
        //achou um no do tipo 4: e preciso fragmenta-lo e reequilibrar a arvore 
        if(i->esq != NULL && i->dir != NULL && i->esq->cor == true && i->dir->cor == true) 
        {
            i->cor = true;
            i->esq->cor = i->dir->cor = false;
            if(i == a->raiz) 
            {
                i->cor = false;
            } 
            else if(pai->cor == true) 
            {
                balancear(a, bisavo, avo, pai, i);
            }
        }
        if(compare(x, i->elemento) < 0)
        {
            inserirRec(a, x, avo, pai, i, i->esq);
        } 
        else if(compare(x, i->elemento) > 0)
        {
            inserirRec(a, x, avo, pai, i, i->dir);
        }
    }
} //end inserirRec

//inserir iterativo
void inserir(Alvinegra *a, Veiculo x)
{
    if(a->raiz == NULL)
    {
        a->raiz = novoNo(x, false);
    }
    else
    {
        inserirRec(a, x, NULL, NULL, NULL, a->raiz);
    }
    a->raiz->cor = false;
} //end inserir

//funcao principal
int main()
{
    char* caminho;
    //tentara abrir no caminho linux
    FILE* teste = fopen("/tmp/veiculos.csv", "r");
    //se funcionar
    if(teste != NULL)
    {
        fclose(teste);
        //caminho linux
        caminho = "/tmp/veiculos.csv";
    }
    else
    {
        //se falhar, usar o caminho windows
        caminho = "veiculos.csv";
    }

    int totalVeiculos = 0;
    Veiculo* veiculos = lerCsv(caminho, &totalVeiculos);

    //arvore bicolor
    Alvinegra* arvore = novaAlvinegra();

    int id;
    //enquanto nao chegar no final do arquivo com -1
    while(scanf("%d", &id) == 1 && id != -1)
    {
        bool controle = false;
        for(int i = 0; i < totalVeiculos && !controle; i++) 
        {
            if(veiculos[i].id == id) 
            {
                //se for o veiculo com o id procurado, inserir na árvore
                inserir(arvore, veiculos[i]);
                controle = true;
            }
        }
    }

    char entrada[150];
    //ler a primiera entrada, le ate antes da quebra de linha
    //espaco em branco para descartar o zn que sobrou depois de -1
    scanf(" %[^\n]", entrada);
    //pesquisar elementos na arvore
    while(strcmp(entrada, "FIM") != 0)
    {
        printf("raiz ");
        if(pesquisar(entrada, arvore->raiz)){ printf("SIM\n"); }
        else{ printf("NAO\n"); }

        //ler a proxima entrada, descarta a quebra de linha que sobrou da leitura anterior
        scanf(" %[^\n]", entrada);
    }

    //imprimir arvore com caminhamento em ordem
    caminharEn(arvore->raiz);

} //end main