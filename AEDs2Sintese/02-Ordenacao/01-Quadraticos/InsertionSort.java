package Ordenacao.Quadraticos;

import java.util.Arrays;

public class InsertionSort {

    public void ordenar(int[] array) {

        for(int i = 1; i < array.length; i++) {

            int temp = array[i];
            int j = i - 1;

            while(j >= 0 && array[j] > temp) {
                array[j + 1] = array[j];
                j--;
            }

            array[j + 1] = temp;
        }
    }

    // Método principal para demonstração
    public static void main(String[] args) {

        int[] array = {8, 3, 5, 1, 9, 2, 7, 4};

        InsertionSort insertion = new InsertionSort();

        System.out.println("=== INSERTION SORT ===");

        System.out.println("Antes:  " + Arrays.toString(array));

        insertion.ordenar(array);

        System.out.println("Depois: " + Arrays.toString(array));
    }
}
