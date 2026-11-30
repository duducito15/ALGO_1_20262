package funciones;

public class BiblioMatematicas {

    public static int sumar(int x, int y) {
        return x + y;
    }

    public static int restar(int x, int y) {
        return x - y;
    }

    public static int multiplicar(int x, int y) {
        return x * y;
    }

    public static double dividir(int x, int y) {

        if (y == 0) {
            return 0;
        } else {
            return (double) x / (double) y;
        }
    }

    public static void mostrarResultado(double resultado) {
        System.out.println("El resultado es: " + resultado);
    }

}
