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

public class AVlcontarMaioresQueX 
{
    private No raiz; 

	public AVlcontarMaioresQueX () 
    {
		raiz = null;
	}

    public int maiorQueX(int x)
    {
        return contar(raiz, x);
    }

    private int contar(No i, int x)
    {
        int qnt = 0;
        if(i != null)
        {
            if(i.elemento > x) qnt++;
            qnt = qnt + contar(i.esq, x) + contar(i.dir, x);
        }
        return qnt;
    }
}
