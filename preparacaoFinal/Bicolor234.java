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

public class Bicolor234 {
    No raiz;

    BicolorNosPretos() {
        raiz = new No();
    }

    void mostrar234()
    {
        mostrar234(raiz, 0);
    }

    void mostrar234(No i, int nivel)
    {
        //caso base
        if(i == null) return;
        //calcular qnt de espacos
        String espaco = "";
        for(int j = 0; j < nivel; j++) 
        {
            espaco = espaco + " ";
        }
        //verificar se é no tipo 4
        boolean esqVermelho = (i.esq != null && i.esq.cor);
        boolean dirVermelho = (i.dir != null && i.dir.cor);
        //dado resultados, imprimir 
        String r = espaco + "["; //sempre vai ter colchete
        if(esqVermelho) r = r + i.esq.elemento + " ";
        r = r + i.elemento;
        if(dirVermelho) r = r + " " + i.dir.elemento;
        r = r + "]";    //fechar colchete

        System.out.println(r);

        //se o filho for vermelho, nao precisa checar o debaixo
        if(esqVermelho) 
        {
            mostrar234(i.esq.esq, nivel+1);
            mostrar234(i.esq.dir, nivel+1);
        }
        else
        {
            mostrar234(i.esq, nivel+1);
        }

        if(dirVermelho)
        {
            mostrar234(i.dir.esq, nivel+1);
            mostrar234(i.dir.dir, nivel+1);
        }
        else
        {
            mostrar234(i.dir, nivel+1);
        }
    }
    
}
