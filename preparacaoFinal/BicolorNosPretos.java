class No {
    public int elemento;
    public boolean cor; // true: vermelho; false: preto
    public No esq, dir;

    public No()
    {
        this(0);
    }

    public No(int elemento) {
        this(elemento, false, null, null);
    }

    public No(int elemento, boolean cor) {
        this(elemento, cor, null, null);
    }

    public No(int elemento, boolean cor, No esq, No dir) {
        this.elemento = elemento;
        this.cor = cor;
        this.esq = esq;
        this.dir = dir;
    }
}

public class BicolorNosPretos {
    No raiz;

    //nos prestos dos dois lados da subarvore ser igual
    BicolorNosPretos() {
        raiz = new No();
    }

    int qntPretos(No i)
    {
        //caso base
        if(i == null) return 1;
        //descobrir qnts pretos na esq e na dir
        int esq = qntPretos(i.esq);
        int dir = qntPretos(i.dir);
        //verificar se ainda sao iguais
        if(esq != dir || esq == -1 || dir == -1) return -1;
        //se chegou aqui, esq == dir
        //conferir se no atual é preto ou nao
        int qntAtual = (!i.cor) ? 1 : 0;
        //somar com esq pq tanto faz, e sq = dir
        return esq + qntAtual;
    }

    //nos pretos ate a folha
    //retornar se é a mesma quantidade
    boolean contarPretosAteFolha(No i)
    {
        //caso base
        if(i == null) return true;
        int r = contar(raiz);
        return r >= 0;
    }

    int contar(No i)
    {
        //caso base
        if(i == null) return 1;
        //criar variaveis de contagem
        int qntEsq = contar(i.esq);
        int qntDir = contar(i.dir);
        //verificar se ainda atende condicao
        if(qntEsq != qntDir || qntEsq == -1 || qntDir == -1)
            return -1;
        //continuar contando
        /*if(!i.cor) return qntEsq + 1;
        else return qntEsq;*/
        int atual = !i.cor ? 1 : 0;
        return qntEsq + atual;
    }

    int alturaArvore(No i)
    {
        //caso a arvore esteja vazia, -1 soma com 1 do return = 0
        if(i == null) return -1;
        return 1 + Math.max(alturaArvore(i.esq), alturaArvore(i.dir));
    }

    int contarCorFalsa(No i)
    {
        if(i == null) return 0;
        int atual = !i.cor ? 1 : 0;
        return atual + contarCorFalsa(i.esq) + contarCorFalsa(i.dir);
    }
    
}
