import java.util.Arrays;

public class BubbleSortOptimizado {

    // Implementa Bubble Sort optimizado sobre una copia del arreglo original.
    // Usa la bandera boolean huboIntercambio para detenerse temprano si ya está ordenado.
    // Cuenta comparaciones e intercambios y retorna MetricasOrdenamiento.
    public MetricasOrdenamiento ordenar(int[] original) {
        if (original == null) {
            return new MetricasOrdenamiento(new int[0], 0, 0);
        }

        int[] copia = Arrays.copyOf(original, original.length);
        int n = copia.length;
        int comparaciones = 0;
        int intercambios = 0;

        for (int i = 0; i < n - 1; i++) {
            boolean huboIntercambio = false;

            for (int j = 0; j < n - 1 - i; j++) {
                comparaciones++;
                if (copia[j] > copia[j + 1]) {
                    int temp = copia[j];
                    copia[j] = copia[j + 1];
                    copia[j + 1] = temp;
                    intercambios++;
                    huboIntercambio = true;
                }
            }

            if (!huboIntercambio) {
                break;
            }
        }

        return new MetricasOrdenamiento(copia, comparaciones, intercambios);
    }
}
