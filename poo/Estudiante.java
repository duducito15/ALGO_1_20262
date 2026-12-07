package poo;

public class Estudiante {
    double nota1;
    double nota2;
    double nota3;

    public Estudiante(double n1, double n2, double n3) {
        this.nota1 = n1;
        this.nota2 = n2;
        this.nota3 = n3;
    }

    public double calcularPromedio() {
        return (nota1 + nota2 + nota3) / 3.0;
    }

}
