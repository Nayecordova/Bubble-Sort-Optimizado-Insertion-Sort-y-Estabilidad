import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        ComparadorEscenarios comparador = new ComparadorEscenarios();
        VerificadorEstabilidad verificador = new VerificadorEstabilidad();

        comparador.comparar("Aleatorio", new int[]{8, 3, 5, 1, 9, 2});
        comparador.comparar("Casi ordenado", new int[]{1, 2, 3, 5, 4, 6});
        comparador.comparar("Invertido", new int[]{6, 5, 4, 3, 2, 1});

        RegistroNota[] acta = {
            new RegistroNota("Ana", 9.0),
            new RegistroNota("Luis", 7.5),
            new RegistroNota("Carla", 9.0),
            new RegistroNota("Mateo", 8.0)
        };
        RegistroNota[] actaOrdenada = verificador.ordenarPorNotaEstable(acta);
        System.out.println("Estabilidad notas: " + Arrays.toString(actaOrdenada));
    }
}
