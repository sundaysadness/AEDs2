import java.util.Scanner;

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

public class AVL 
{
	private No raiz; 

	public AVL() 
    {
		raiz = null;
	}

	public void caminharEn() 
    {
		caminharEn(raiz);
		System.out.println();
	}

	private void caminharEn(No i) 
    {
		if(i != null) 
        {
			if(i.esq != null) 
            {
				caminharEn(i.esq); 
				System.out.print(" "); 
			}
			System.out.print(i.elemento + "(" + No.getNivel(i) + ")(fb=" + No.getFator(i) + ")");
			if(i.dir != null) 
            {
				System.out.print(" "); 
				caminharEn(i.dir); 
			}
		}
	}

	public void inserir(int x) throws Exception 
    {
		raiz = inserir(x, raiz);
	}

	private No inserir(int x, No i) throws Exception 
    {
		if (i == null) 
        {
			i = new No(x);
		} else if(x < i.elemento) 
        {
			i.esq = inserir(x, i.esq);
		} else if(x > i.elemento) 
        {
			i.dir = inserir(x, i.dir);
		} else 
        {
			throw new Exception("Elemento repetido");
		}
		return balancear(i); 
	}

	private No balancear(No no) 
    {
		if (no != null) 
        { 
			int fator = No.getFator(no);
			if (fator == 2) 
            { 
				if (No.getFator(no.dir) == -1) 
                { 
					no.dir = rotacionarDir(no.dir);
				}
				no = rotacionarEsq(no);
			} else if (fator == -2) 
            { 
				if (No.getFator(no.esq) == 1) 
                { 
					no.esq = rotacionarEsq(no.esq);
				}
				no = rotacionarDir(no);
			} else 
            {
				no.setNivel(); 
			}
		}
		return no;
	}

	private No rotacionarEsq(No no) 
    {
		No noDir = no.dir;
		No noDirEsq = noDir.esq;
		noDir.esq = no;
		no.dir = noDirEsq;
		no.setNivel(); 
		noDir.setNivel();
		return noDir;
	}

	private No rotacionarDir(No no) 
    {
		No noEsq = no.esq;
		No noEsqDir = noEsq.dir;
		noEsq.dir = no;
		no.esq = noEsqDir;
		no.setNivel();
		noEsq.setNivel();
		return noEsq;
	}

	public static void main(String[] args) throws Exception 
    {
		Scanner sc = new Scanner(System.in);

		while (sc.hasNextInt()) {
			int n = sc.nextInt();
			AVL arvore = new AVL();
			for(int i = 0; i < n; i++) 
            {
				arvore.inserir(sc.nextInt());
			}
			arvore.caminharEn();
		}
		sc.close();
	}
}
