import java.util.*;

class No
{
    public int elemento;
    public No esq, dir;
}

public class AVLdesbalanceados 
{
    private No raiz;

    public int contarNosNaoBalanceados()
    {
        return contar(raiz);
    }

    int altura(No i)
    {
        //caso base
        if(i == null) return -1;
        return 1 + Math.max(altura(i.esq), altura(i.dir));
    }

    //convencao h(dir) - h (esq)
    private int contar(No i)
    {
        //caso base
        if(i == null) return 0;
        //variavel de contagem
        int qnt = 0;
        //validar condicao
        int fb = altura(i.dir) - altura(i.esq);
        if(fb != 1 && fb != -1 && fb != 0) qnt++;
        //percorrer restante da arvore
        qnt = qnt + contar(i.esq) + contar(i.dir);
        //retornar
        return qnt;
    }

    //mc O(1) arvore esta vazia, raiz == null
    //   O(n & lg n)
    //pc O(n) percorre todos os nos da arvore (contar)
    //   O(n) altura
    //pc -> O(n^2) arvore degenerada
}
