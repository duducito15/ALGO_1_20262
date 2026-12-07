package poo;

public class PruebaPromedio {
    public static void main(String[] args) {

        System.out.println("CALCULAR PROMESDIO DE 3 NOTAS");
        System.out.println("Ingrese la primera nota: ");
        double n1 = Double.parseDouble(System.console().readLine());
        System.out.println("Ingrese la segunda nota: ");
        double n2 = Double.parseDouble(System.console().readLine());
        System.out.println("Ingrese la tercera nota: ");
        double n3 = Double.parseDouble(System.console().readLine());
        Estudiante sandro = new Estudiante(n1, n2, n3);
        
        Estudiante dayra = new Estudiante(10, 11, 9);

        System.out.println("Promedio de Sandrito:" + sandro.calcularPromedio());
        System.out.println("Promedio de Dayrita:" + dayra.calcularPromedio());
    }
}
