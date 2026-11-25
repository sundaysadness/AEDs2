import java.util.Scanner;

class No 
{
	public boolean cor;		//false = preto  true = vermelho
	public int elemento;
	public No esq, dir;

	public No(int elemento)
	{
		this(elemento, false, null, null);
	}

	public No(int elemento, boolean cor) 
    {
		this.cor = cor;
		this.elemento = elemento;
		this.esq = this.dir = null;
	}

	public No(int elemento, boolean cor, No esq, No dir) 
	{
		this.elemento = elemento; 
		this.cor = cor;
		this.esq = esq; 
		this.dir = dir;
	}

	
}

public class ArvoreBicolor
{
	private No raiz; 

	public ArvoreBicolor() 
    {
		raiz = null;
	}

	public boolean isNoTipoQuatro(No i)
	{
		return (i.dir != null && i.esq != null 
				&& i.dir.cor == true && i.esq.cor == true //os dois filhos sao vermelho
				&& i.cor == false); //e o pai é preto
	}

	private void fragmentar(No i)  //fazer inversao das cores
	{
		i.cor = true;
		i.dir.cor = i.esq.cor = false;
		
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
			System.out.print(i.elemento + "(cor=" + (i.cor ? 1 : 0) + ")");
			if(i.dir != null) 
            {
				System.out.print(" "); 
				caminharEn(i.dir); 
			}
		}
	}

	//inserir iterativo
	public void inserir(int x) throws Exception
    {
		if(raiz == null)
		{
			raiz = new No(x);  //raiz sendo sempre preta
		}
		else
		{
			inserir(x, null, null, null, raiz);
		}
		raiz.cor = false;
	}

	//inserir recursivo
	private void inserir(int x, No bisavo, No avo, No pai, No i) throws Exception
    {
		if(i == null) 
		{
			if(x < pai.elemento) 
			{ 
				i = pai.esq = new No(x, true); 
			}
			else { i = pai.dir = new No(x, true); }
			if (pai.cor == true) { balancear(bisavo, avo, pai, i); }
		} 
		else 
		{
			if(isNoTipoQuatro(i)) 
			{
				fragmentar(i);
				if(i == raiz) { i.cor = false; }
				else if(pai.cor == true) { balancear(bisavo, avo, pai, i); }
			}
			if(x < i.elemento) { inserir(x, avo, pai, i, i.esq); }
			else if(x > i.elemento) { inserir(x, avo, pai, i, i.dir); }
			else { throw new Exception("Elemento repetido"); }
		}
	}

	private void balancear(No bisavo, No avo, No pai, No i) 
    {
		if(pai.elemento > avo.elemento)
		{
			if(i.elemento > pai.elemento)
			{
				avo = rotacaoEsq(avo);
			}
			else
			{
				avo = rotacaoDirEsq(avo);
			}
		}
		else
		{
			if(i.elemento < pai.elemento)
			{
				avo = rotacaoDir(avo);
			}
			else
			{
				avo = rotacaoEsqDir(avo);
			}
		}

		if(bisavo == null)
		{
			raiz = avo;
		}
		else if(avo.elemento < bisavo.elemento) { bisavo.esq = avo; }
		else 
		{ 
			bisavo.dir = avo; 
		}

		avo.cor = false; //elemento central: preto
		avo.esq.cor = avo.dir.cor = true; //seus filhos: vermelhos
	}

	private No rotacaoEsq(No no) 
    {
		No noDir = no.dir;  //filho
		no.dir = noDir.esq; //esquerda recebe esquerda do filho
		noDir.esq = no;			//direita recebe o no
		return noDir;
	}

	private No rotacaoDir(No no) 
    {
		No noEsq = no.esq;  //filho
		no.esq = noEsq.dir;	//esquerda recebe direita do filho
		noEsq.dir = no; 	//direita recebe o no
		return noEsq;
	}

	private No rotacaoDirEsq(No no)
	{
		no.dir = rotacaoDir(no.dir);
		return rotacaoEsq(no);
	}

	private No rotacaoEsqDir(No no)
	{
		no.esq = rotacaoEsq(no.esq);
		return rotacaoDir(no);
	}

	public static void main(String[] args) throws Exception 
    {
		Scanner sc = new Scanner(System.in);

		while(sc.hasNextInt()) 
		{
			int n = sc.nextInt();
			ArvoreBicolor arvore = new ArvoreBicolor();
			for(int i = 0; i < n; i++) 
            {
				arvore.inserir(sc.nextInt());
			}
			arvore.caminharEn();
		}
		sc.close();
	}
}