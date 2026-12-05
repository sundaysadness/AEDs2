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

public class Bicolor {
    No raiz;

    Bicolor() {
        raiz = new No();
    }

    boolean isNoTipoQuatro(No i) {
        return (i.esq != null && i.dir != null &&
                i.esq.cor == true && i.dir.cor == true);
    }

    void fragmentar(No i) { // supondo que i seja um 4-nó
        i.cor = true;
        i.esq.cor = i.dir.cor = false;
    }

    public void inserir(int x) throws Exception {
        if (raiz == null) {
            raiz = new No(x); // a raiz é sempre preta
        } else {
            inserir(x, null, null, null, raiz);
        }
        raiz.cor = false;
    }

    private void inserir(int x, No bisavo, No avo, No pai, No i) throws Exception {
        if (i == null) {
            if (x < pai.elemento) {
                i = pai.esq = new No(x, true);
            } else {
                i = pai.dir = new No(x, true);
            }
            if (pai.cor == true) {
                balancear(bisavo, avo, pai, i);
            }
        } else {
            if (isNoTipoQuatro(i)) {
                fragmentar(i);
                if (i == raiz) {
                    i.cor = false;
                } else if (pai.cor == true) {
                    balancear(bisavo, avo, pai, i);
                }
            }
            if (x < i.elemento) {
                inserir(x, avo, pai, i, i.esq);
            } else if (x > i.elemento) {
                inserir(x, avo, pai, i, i.dir);
            } else {
                throw new Exception("Elemento repetido");
            }
        }
    }

    private void balancear(No bisavo, No avo, No pai, No i) {
        if (pai.elemento > avo.elemento) {
            if (i.elemento > pai.elemento) {
                avo = rotacaoEsq(avo);
            } else {
                avo = rotacaoDirEsq(avo);
            }
        } else {
            if (i.elemento < pai.elemento) {
                avo = rotacaoDir(avo);
            } else {
                avo = rotacaoEsqDir(avo);
            }
        }
        if (bisavo == null) {
            raiz = avo;
        } else if (avo.elemento < bisavo.elemento) {
            bisavo.esq = avo;
        } else {
            bisavo.dir = avo;
        }
        avo.cor = false; // elemento central: preto
        avo.esq.cor = avo.dir.cor = true; // seus filhos: vermelhos
    }

    No rotacaoDir(No no) {
        No filho = no.esq;
        no.esq = filho.dir;
        filho.dir = no;
        return filho;
    }

    No rotacaoEsq(No no) {
        No filho = no.dir;
        no.dir = filho.esq;
        filho.esq = no;
        return filho;
    }

    No rotacaoDirEsq(No no) {
        no.dir = rotacaoDir(no.dir);
        return rotacaoEsq(no);
    }

    No rotacaoEsqDir(No no) {
        no.esq = rotacaoEsq(no.esq);
        return rotacaoDir(no);
    }
}
