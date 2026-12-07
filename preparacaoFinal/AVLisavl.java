/*
Considere as classes abaixo que representam uma Árvore Binária. 
Você deve implementar o método isAVL na classe Arvore, que verifica 
se a árvore é uma Árvore Binária de Busca e, ao mesmo tempo, uma 
Árvore AVL. Faça a análise de complexidade da sua função
*/

class No {
    public int elemento;
    public No esq, dir;
}

public class AVLisavl {
    private No raiz;

    // Implemente o método aqui
    public boolean isAVL() {
        return verificar(raiz);
    }

    private boolean verificar(No no) {
        if (no == null)
            return true;

        // Verifica ABB
        if (no.esq != null && no.esq.elemento >= no.elemento)
            return false;

        if (no.dir != null && no.dir.elemento <= no.elemento)
            return false;

        int he = altura(no.esq);
        int hd = altura(no.dir);

        // Verifica AVL
        if (he - hd > 1 || hd - he > 1)
            return false;

        return verificar(no.esq) && verificar(no.dir);
    }

    private int altura(No no) {
        if (no == null)
            return -1;

        int he = altura(no.esq);
        int hd = altura(no.dir);

        return 1 + Math.max(he, hd);
    }
}
