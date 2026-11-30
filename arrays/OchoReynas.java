package arrays;

public class OchoReynas {

    private static final int N = 8;
    private static int soluciones = 0;

    public static void main(String[] args) {
        int[] tablero = new int[N]; // tablero[fila] = columna donde está la reina
        resolver(tablero, 0);
        System.out.println("Total de soluciones: " + soluciones);
    }

    private static void resolver(int[] tablero, int fila) {
        if (fila == N) {
            soluciones++;
            imprimirTablero(tablero);
            return;
        }

        for (int col = 0; col < N; col++) {
            if (esSeguro(tablero, fila, col)) {
                tablero[fila] = col;
                resolver(tablero, fila + 1);
                // No hace falta limpiar tablero[fila] porque será sobrescrito
            }
        }
    }

    private static boolean esSeguro(int[] tablero, int filaActual, int colActual) {
        for (int filaAnterior = 0; filaAnterior < filaActual; filaAnterior++) {
            int colAnterior = tablero[filaAnterior];

            // Misma columna o misma diagonal
            if (colAnterior == colActual ||
                    Math.abs(colAnterior - colActual) == Math.abs(filaAnterior - filaActual)) {
                return false;
            }
        }
        return true;
    }

    private static void imprimirTablero(int[] tablero) {
        System.out.println("Solución #" + soluciones + ":");
        for (int fila = 0; fila < N; fila++) {
            for (int col = 0; col < N; col++) {
                System.out.print(tablero[fila] == col ? "Q " : ". ");
            }
            System.out.println();
        }
        System.out.println();
    }
}
