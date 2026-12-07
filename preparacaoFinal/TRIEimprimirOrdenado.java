public class TRIEimprimirOrdenado {
    // 3. TRIE com lista de filhos (Celula)
    public void imprimirOrdenado() {
        imprimirOrdenado(raiz, "");
    }

    private void imprimirOrdenado(No no, String palavra) {

        if (no.fimPalavra) {
            System.out.println(palavra);
        }

        for (char c = 'a'; c <= 'z'; c++) {

            Celula atual = no.primeiro;

            while (atual != null && atual.elemento != c) {
                atual = atual.prox;
            }

            if (atual != null) {
                imprimirOrdenado(atual.no, palavra + c);
            }
        }
    }

    // 1. TRIE com vetor de 256 posições
    public void imprimirOrdenado() {
        imprimirOrdenado(raiz, "");
    }

    private void imprimirOrdenado(No no, String palavra) {

        if (no.fim) {
            System.out.println(palavra);
        }

        for (int i = 0; i < 256; i++) {

            if (no.prox[i] != null) {

                char c = (char) i;

                imprimirOrdenado(no.prox[i], palavra + c);
            }
        }
    }

    // 2. TRIE com vetor de 26 posições

    public void imprimirOrdenado() {
        imprimirOrdenado(raiz, "");
    }

    private void imprimirOrdenado(NoTrie no, String palavra) {

        if (no.frequencia > 0) {
            System.out.println(palavra);
        }

        for (int i = 0; i < 26; i++) {

            if (no.filhos[i] != null) {

                char c = (char) ('a' + i);

                imprimirOrdenado(no.filhos[i], palavra + c);
            }
        }
    }

}
