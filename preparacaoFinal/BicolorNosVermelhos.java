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

public class BicolorNosVermelhos {
    //contar total de nos vermelhos
    int contarVermelhos(No i)
    {
        if(i == null) return 0;
        //armazenar valor em um variavel
        int atual = (i.cor) ? 1 : 0;
        return atual + contarVermelhos(i.esq) + contarVermelhos(i.dir);
    }

    //verificar se todos os caminhos tem a mesma qnt de nos vermelhos
    boolean vermelhosAteFolha(No i)
    {
        if(i == null) return true;
        int r = contar(i);
        return r >= 0;
    }

    int contar(No i)
    {
        if(i == null) return 0;
        //criar variaveis
        int qntEsq = contar(i.esq);
        int qntDir = contar(i.dir);
        //conferir se ainda atende condicao
        if(qntEsq != qntDir || qntDir == -1 || qntEsq == -1)
            return -1;
        int atual = (i.cor) ? 1 : 0;
        return qntEsq + atual;
    }
}
