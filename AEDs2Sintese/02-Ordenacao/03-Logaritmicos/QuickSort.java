package Ordenacao.Logaritmicos;

import java.util.Arrays;

public class QuickSort {

    // Método de troca
    public void swap(int[] vet, int i, int j) {
        int temp = vet[i];
        vet[i] = vet[j];
        vet[j] = temp;
    }

    // Algoritmo QuickSort
    public void quicksort(int[] vet, int esq, int dir) {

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
            quicksort(vet, esq, j);
        }

        if(i < dir) {
            quicksort(vet, i, dir);
        }
    }

    // Método principal para demonstração
    public static void main(String[] args) {

        int[] vet = {8, 3, 5, 1, 9, 2, 7, 4};

        QuickSort quick = new QuickSort();

        System.out.println("=== QUICK SORT ===");

        System.out.println("Antes:  " + Arrays.toString(vet));

        quick.quicksort(vet, 0, vet.length - 1);

        System.out.println("Depois: " + Arrays.toString(vet));
    }
}
