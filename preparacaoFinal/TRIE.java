class No {
    char elemento;
    No[] prox; // um filho por caractere
    boolean fim; // termina palavra aqui?
    final int TAM = 256;

    No() {
        this(' ');
    }

    No(char elemento) {
        this.elemento = elemento;
        prox = new No[TAM]; // todos começam null
        fim = false;
    }
}

class ArvoreTrie {
    No raiz;

    ArvoreTrie() {
        raiz = new No();
    }

    // inserir recursivo
    public void inserir(String s) throws Exception {
        inserir(s, raiz, 0);
    }

    private void inserir(String s, No no, int i) throws Exception {
        if (i == s.length()) { // acabou a palavra
            if (no.fim)
                throw new Exception("Erro: repetida!");
            no.fim = true;
        } else {
            char c = s.charAt(i);
            if (no.prox[c] == null) {
                no.prox[c] = new No(c); // cria o caminho
            }
            inserir(s, no.prox[c], i + 1); // desce um nível
        }
    }

    // inserir iterativo
    public int inserir(String s) throws Exception {
        No no = raiz;
        int criados = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (no.prox[c] == null) {
                no.prox[c] = new No(c);
                criados++;
            }
            no = no.prox[c]; // desce um nível
        }
        if (no.fim)
            throw new Exception("Erro: repetida!");
        no.fim = true;
        return criados;
    }

    public boolean pesquisar(String s) {
        return pesquisar(s, raiz, 0);
    }

    private boolean pesquisar(String s, No no, int i) {
        if (i == s.length())
            return no.fim; // acabou a palavra
        No filho = no.prox[s.charAt(i)];
        if (filho == null)
            return false; // caminho não existe
        return pesquisar(s, filho, i + 1);
    }

    public boolean pesquisarIterativo(String s) {
        No no = raiz;
        for (int i = 0; i < s.length() && no != null; i++) {
            no = no.prox[s.charAt(i)];
        }
        return no != null && no.fim;
    }

    public void listarPrefixo(String p) {
        No no = raiz;
        for (int i = 0; i < p.length() && no != null; i++) {
            no = no.prox[p.charAt(i)]; // passo 1: desce
        }
        if (no != null)
            mostrar(p, no); // passo 2: subárvore
    }

    private void mostrar(String s, No no) {
        if (no.fim)
            System.out.println(s);
        for (int c = 0; c < no.prox.length; c++) {
            if (no.prox[c] != null) {
                mostrar(s + (char) c, no.prox[c]);
            }
        }
    }

    public void mostrar() {
        mostrar("", raiz);
    } // todas

    public void remover(String s) throws Exception {
        remover(s, raiz, 0);
    }

    // retorna true se o nó ficou inútil (o pai deve apagá-lo)
    private boolean remover(String s, No no, int i) throws Exception {
        if (i == s.length()) {
            if (!no.fim)
                throw new Exception("Erro: não existe!");
            no.fim = false;
        } else {
            char c = s.charAt(i);
            if (no.prox[c] == null)
                throw new Exception("Erro: não existe!");
            if (remover(s, no.prox[c], i + 1)) {
                no.prox[c] = null; // apaga o filho inútil
                no.nFilhos--;
            }
        }
        return !no.fim && no.nFilhos == 0;
    }
}
