package Ordenacao.Quadraticos;

import java.util.Arrays;

public class BubbleSort {

    public void swap(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    public void ordenar(int[] array) {

        for(int i = array.length - 1; i > 0; i--) {

            for(int j = 0; j < i; j++) {

                if(array[j] > array[j + 1]) {
                    swap(array, j, j + 1);
                }
            }
        }
    }

    public static void main(String[] args) {

        int[] array = {8, 3, 5, 1, 9, 2, 7, 4};

        BubbleSort bubble = new BubbleSort();

        System.out.println("=== BUBBLE SORT ===");

        System.out.println("Antes:  " + Arrays.toString(array));

        bubble.ordenar(array);

        System.out.println("Depois: " + Arrays.toString(array));
    }
}

