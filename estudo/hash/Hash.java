import java.util.*;

class Hash
{
    String tabela[];
    int m;
    int r;
    int nr;

    public Hash(int m, int r)
    {
        this.m = m;
        this.r = r;
        this.nr = 0;
        this.tabela = new String[this.m + this.r];
        for(int i = 0; i < m + r; i++)
        {
            tabela[i] = null;
        }
    }

    private int hash(String chave)
    {
        int soma = 0;
        for(int i = 0; i < chave.length(); i++)
        {
            soma = soma + (int)chave.charAt(i);
        }
        return soma % this.m;
    }

    public boolean pesquisar(String chave)
    {
        int pos = hash(chave);

        if(tabela[pos] != null && tabela[pos].equals(chave))
        {
            return true;
        }

        for(int i = this.m; i < this.m + this.nr; i++)
        {
            if (tabela[i] != null && tabela[i].equals(chave))
            {
                return true;
            }
        }
        return false;
    }

    public void inserir(String chave)
    {
        if(pesquisar(chave))
        {
            System.out.println("O valor e duplicado, Erro");
            return;
        }

        int pos = hash(chave);

        if(tabela[pos] == null)
        {
            tabela[pos] = chave;
        }
        else if(this.nr < this.r)
        {
            tabela[this.m + this.nr] = chave;
            this.nr++;
        }
        else
        {
            System.out.println("O valor da reserva esta cheio, Erro");
        }
    }

    public int remover(String chave)
    {
        int pos = hash(chave);

        if(tabela[pos] != null && tabela[pos].equals(chave))
        {
            tabela[pos] = null;
            return 1;
        }

        for(int i = this.m; i < this.m + this.nr; i++)
        {
            if(tabela[i] != null && tabela[i].equals(chave))
            {
                for(int j = i; j < this.m + this.nr - 1; j++)
                {
                    tabela[j] = tabela[j + 1];
                }
                tabela[this.m + this.nr - 1] = null;
                this.nr--;
                return 1;
            }
        }
        return -1;
    }

    public void mostrar()
    {
        for(int i = 0; i < this.m + this.r; i++)
        {
            String area = (i < this.m) ? "Principal" : "Reserva";
            String valor = (tabela[i] == null) ? "-" : tabela[i];
            System.out.println(i + " " + area + " " + valor);
        }
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        Hash h = new Hash(11, 3);

        while(sc.hasNext())
        {
            String op = sc.next();

            if(op.equals("I"))
            {
                String nome = sc.next();
                h.inserir(nome);
            }
            else if(op.equals("R"))
            {
                String nome = sc.next();
                int resp = h.remover(nome);
                if(resp == -1)
                {
                    System.out.println("Erro");
                }
            }
            else if(op.equals("P"))
            {
                String nome = sc.next();
                System.out.println(h.pesquisar(nome) ? "sim" : "nao");
            }
            else if(op.equals("M"))
            {
                h.mostrar();
            }
        }
        sc.close();
    }
}