package poo;

public class PruebaPromedio {
    public static void main(String[] args) {
        Estudiante sandro = new Estudiante(13, 12, 10);
        Estudiante dayra = new Estudiante(10, 11, 9);

        System.out.println("Promedio de Sandrito:" + sandro.calcularPromedio());
        System.out.println("Promedio de Dayrita:" + dayra.calcularPromedio());
    }
}
