package Ordenacao.Logaritmicos;

import java.util.Arrays;

public class MergeSort {

    // Algoritmo MergeSort
    public void mergesort(int[] vet, int esq, int dir) {

        if(esq < dir) {

            int meio = (esq + dir) / 2;

            mergesort(vet, esq, meio);

            mergesort(vet, meio + 1, dir);

            intercalar(vet, esq, meio, dir);
        }
    }

    // Método de intercalação
    public void intercalar(int[] vet, int esq, int meio, int dir) {

        // Tamanho dos dois subvetores
        int nEsq = meio - esq + 1;
        int nDir = dir - meio;

        // Arrays auxiliares
        int[] vetEsq = new int[nEsq];
        int[] vetDir = new int[nDir];

        // Copia os elementos para o vetor esquerdo
        for(int i = 0; i < nEsq; i++) {
            vetEsq[i] = vet[esq + i];
        }

        // Copia os elementos para o vetor direito
        for(int i = 0; i < nDir; i++) {
            vetDir[i] = vet[meio + 1 + i];
        }

        int iEsq = 0;
        int iDir = 0;
        int i = esq;

        // Intercala os elementos em ordem crescente
        while(iEsq < nEsq && iDir < nDir) {

            if(vetEsq[iEsq] <= vetDir[iDir]) {
                vet[i++] = vetEsq[iEsq++];
            } else {
                vet[i++] = vetDir[iDir++];
            }
        }

        // Copia os elementos restantes da esquerda
        while(iEsq < nEsq) {
            vet[i++] = vetEsq[iEsq++];
        }

        // Copia os elementos restantes da direita
        while(iDir < nDir) {
            vet[i++] = vetDir[iDir++];
        }
    }

    // Método principal para demonstração
    public static void main(String[] args) {

        int[] vet = {8, 3, 5, 1, 9, 2, 7, 4};

        MergeSort merge = new MergeSort();

        System.out.println("=== MERGE SORT ===");

        System.out.println("Antes:  " + Arrays.toString(vet));

        merge.mergesort(vet, 0, vet.length - 1);

        System.out.println("Depois: " + Arrays.toString(vet));
    }
}
