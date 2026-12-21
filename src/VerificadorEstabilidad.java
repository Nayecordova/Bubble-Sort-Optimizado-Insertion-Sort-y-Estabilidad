import java.util.Arrays;

public class VerificadorEstabilidad {

    public RegistroNota[] ordenarPorNotaEstable(RegistroNota[] original) {
        if (original == null) {
            return new RegistroNota[0];
        }

        RegistroNota[] copia = Arrays.copyOf(original, original.length);

        for (int i = 1; i < copia.length; i++) {
            RegistroNota clave = copia[i];
            int j = i - 1;

            while (j >= 0 && copia[j].getNota() > clave.getNota()) {
                copia[j + 1] = copia[j];
                j--;
            }

            copia[j + 1] = clave;
        }

        return copia;
    }
}
