package Ordenacao.Quadraticos;

import java.util.Arrays;

public class SelectionSort {

    // Método de troca
    public void swap(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    // Algoritmo de ordenação
    public void ordenar(int[] array) {

        for(int i = 0; i < array.length - 1; i++) {

            int menor = i;

            for(int j = i + 1; j < array.length; j++) {

                if(array[menor] > array[j]) {
                    menor = j;
                }
            }

            swap(array, menor, i);
        }
    }

    // Método principal para demonstração
    public static void main(String[] args) {

        int[] array = {8, 3, 5, 1, 9, 2, 7, 4};

        SelectionSort selection = new SelectionSort();

        System.out.println("=== SELECTION SORT ===");

        System.out.println("Antes:  " + Arrays.toString(array));

        selection.ordenar(array);

        System.out.println("Depois: " + Arrays.toString(array));
    }
}
