import java.util.Arrays;

public class InsertionSort {

    public MetricasOrdenamiento ordenar(int[] original) {
        if (original == null) {
            return new MetricasOrdenamiento(new int[0], 0, 0);
        }

        int[] copia = Arrays.copyOf(original, original.length);
        long comparaciones = 0;
        long desplazamientos = 0;

        for (int i = 1; i < copia.length; i++) {
            int clave = copia[i];
            int j = i - 1;

            while (j >= 0) {
                comparaciones++;
                if (copia[j] > clave) {
                    copia[j + 1] = copia[j];
                    desplazamientos++;
                    j--;
                } else {
                    break;
                }
            }

            copia[j + 1] = clave;
        }

        return new MetricasOrdenamiento(copia, (int) comparaciones, (int) desplazamientos);
    }
}
