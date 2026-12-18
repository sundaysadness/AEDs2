package Ordenacao.Parciais;

import java.util.Arrays;

public class Parciais {

    // Método auxiliar para troca
    public static void swap(int[] vet, int i, int j) {
        int temp = vet[i];
        vet[i] = vet[j];
        vet[j] = temp;
    }

    // 1. Ordenação parcial por Seleção
    public static void selecao(int[] vet, int k) {

        int n = vet.length;

        for(int i = 0; i < k; i++) {

            int menor = i;

            for(int j = i + 1; j < n; j++) {
                if(vet[menor] > vet[j]) {
                    menor = j;
                }
            }

            swap(vet, menor, i);
        }
    }

    // 2. Ordenação parcial por Inserção
    public static void insercao(int[] vet, int k) {

        int n = vet.length;

        for(int i = 1; i < n; i++) {

            int tmp = vet[i];
            int j = (i < k) ? i - 1 : k - 1;

            while(j >= 0 && vet[j] > tmp) {
                vet[j + 1] = vet[j];
                j--;
            }

            vet[j + 1] = tmp;
        }
    }

    // 3. QuickSort parcial
    public static void quicksort(int[] vet, int esq, int dir, int k) {

        int i = esq;
        int j = dir;
        int pivo = vet[(esq + dir) / 2];

        while(i <= j) {

            while(vet[i] < pivo) {
                i++;
            }

            while(vet[j] > pivo) {
                j--;
            }

            if(i <= j) {
                swap(vet, i, j);
                i++;
                j--;
            }
        }

        if(esq < j) {
            quicksort(vet, esq, j, k);
        }

        if(i < k && i < dir) {
            quicksort(vet, i, dir, k);
        }
    }

    // 4. Demonstração
    public static void main(String[] args) {

        int k = 4;

        int[] original = {8, 3, 5, 1, 9, 2, 7, 4};

        // Seleção
        int[] v1 = original.clone();

        System.out.println("=== SELECAO PARCIAL ===");
        System.out.println("Antes:  " + Arrays.toString(v1));

        selecao(v1, k);

        System.out.println("Depois: " + Arrays.toString(v1));
        System.out.println();

        // Inserção
        int[] v2 = original.clone();

        System.out.println("=== INSERCAO PARCIAL ===");
        System.out.println("Antes:  " + Arrays.toString(v2));

        insercao(v2, k);

        System.out.println("Depois: " + Arrays.toString(v2));
        System.out.println();

        // QuickSort
        int[] v3 = original.clone();

        System.out.println("=== QUICKSORT PARCIAL ===");
        System.out.println("Antes:  " + Arrays.toString(v3));

        quicksort(v3, 0, v3.length - 1, k);

        System.out.println("Depois: " + Arrays.toString(v3));
    }
}
