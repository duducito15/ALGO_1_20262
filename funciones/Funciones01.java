package funciones;
import funciones.BiblioMatematicas;;

public class Funciones01 {

    public static void main(String[] args) {
        int a, b;

        a = Integer.parseInt(System.console().readLine());
        b = Integer.parseInt(System.console().readLine());

        BiblioMatematicas.mostrarResultado(BiblioMatematicas.sumar(a, b));
        BiblioMatematicas.mostrarResultado(BiblioMatematicas.restar(a, b));
        BiblioMatematicas.mostrarResultado(BiblioMatematicas.multiplicar(a, b));
        BiblioMatematicas.mostrarResultado(BiblioMatematicas.dividir(a, b));

    }
}
