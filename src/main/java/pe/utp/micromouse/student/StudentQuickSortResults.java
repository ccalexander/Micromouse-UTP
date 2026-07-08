package pe.utp.micromouse.student;

/**
 * STUB opcional: ordene resultados experimentales por pasos o eficiencia usando Quick Sort.
 */
public final class StudentQuickSortResults {
    
    private StudentQuickSortResults() { }

    public static void sortBySteps(int[] values) {
        if (values == null || values.length <= 1) {
            return;
        }
        // Llamamos al método recursivo principal pasando los límites del arreglo
        quickSort(values, 0, values.length - 1);
    }

    private static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            // Encontrar el índice de partición
            int pivotIndex = partition(arr, low, high);
            
            // Ordenar recursivamente los elementos antes y después de la partición
            quickSort(arr, low, pivotIndex - 1);
            quickSort(arr, pivotIndex + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        // Elegimos el último elemento como pivote
        int pivot = arr[high];
        int i = (low - 1); 

        for (int j = low; j < high; j++) {
            // Si el elemento actual es menor o igual al pivote (orden ascendente)
            if (arr[j] <= pivot) {
                i++;

                // Intercambiar arr[i] y arr[j]
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // Intercambiar el pivote con el elemento en la posición correcta (i + 1)
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }
}