import java.util.Arrays;

public class ComparadorEscenarios {

    private final BubbleSortOptimizado bubble = new BubbleSortOptimizado();
    private final InsertionSort insertion = new InsertionSort();

    public void comparar(String nombreEscenario, int[] datos) {
        System.out.println("=== Escenario: " + nombreEscenario + " ===");
        System.out.println("Entrada: " + Arrays.toString(datos));

        int[] datosBubble = datos.clone();
        int[] datosInsertion = datos.clone();
        MetricasOrdenamiento resBubble = bubble.ordenar(datosBubble);
        MetricasOrdenamiento resInsertion = insertion.ordenar(datosInsertion);

        System.out.println("Bubble Sort optimizado | Comparaciones: " + resBubble.getComparaciones()
            + " | Salida: " + Arrays.toString(datosBubble));

        System.out.println("Insertion Sort           | Comparaciones: " + resInsertion.getComparaciones()
            + " | Salida: " + Arrays.toString(datosInsertion));

        System.out.println();
    }
}
