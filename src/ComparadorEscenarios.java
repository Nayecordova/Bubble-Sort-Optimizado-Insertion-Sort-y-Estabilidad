import java.util.Arrays;

public class ComparadorEscenarios {

    private final BubbleSortOptimizado bubble = new BubbleSortOptimizado();
    private final InsertionSort insertion = new InsertionSort();

    public void comparar(String nombreEscenario, int[] datos) {
        System.out.println("=== Escenario: " + nombreEscenario + " ===");
        System.out.println("Entrada: " + Arrays.toString(datos));

        MetricasOrdenamiento resBubble = bubble.ordenar(datos);
        MetricasOrdenamiento resInsertion = insertion.ordenar(datos);

        System.out.println("Bubble Sort optimizado | Comparaciones: " + resBubble.getComparaciones());

        System.out.println("Insertion Sort          | Comparaciones: " + resInsertion.getComparaciones());
        System.out.println();
    }
}
