class No 
{
	public int elemento;
	public No esq, dir;
	public int nivel; 

	public No(int elemento) 
    {
		this.elemento = elemento;
		this.esq = this.dir = null;
		this.nivel = 1;
	}

	public static int getNivel(No no) 
    {
		return (no == null) ? 0 : no.nivel;
	}

	public void setNivel() 
    {
		nivel = 1 + Math.max(getNivel(esq), getNivel(dir));
	}

	public static int getFator(No no) 
    {   //fator = nivel(dir) - nivel(esq)
		return getNivel(no.dir) - getNivel(no.esq);
	}
}

public class AVLcontarNos1filho 
{
    private No raiz; 

	public AVLcontarNos1filho() 
    {
		raiz = null;
	}

    public int contarNosApenas1Filho()
    {
        return contar(raiz);
    }

    private int contar(No i)
    {
        //caso base
        if(i == null) return 0;
        //variavel de contagem
        int qnt = 0;
        //verificar condicao
        if((i.esq != null && i.dir == null) ||
            (i.esq == null && i.dir != null) )
            qnt++;
        //chamar para o resto da arvore
        qnt = qnt + contar(i.esq);
        qnt = qnt + contar(i.dir);
        //retornar
        return qnt;
    }

    //complexidade: O(n) pc
    //              O(1) mc
}
