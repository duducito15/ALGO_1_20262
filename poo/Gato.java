package poo;

public class Gato {
    // atributos
    String color, raza, sexo;
    int numeroPatas, edad;
    double peso;

    // Métodos

    // 1.constructor
    Gato(String c, String r, String s, int e, int n, double p) {
        this.color = c;
        this.raza = r;
        this.sexo = s;
        this.numeroPatas = n;
        this.edad = e;
        this.peso = p;
    }

    // 2. getter
    String getSexo() {
        return this.sexo;
    }

    String getColor() {
        return this.color;
    }

    // 3 otros metodos
    void maulla() {
        System.out.println("Miauuuuuu miauuu");
    }

    void ronronea() {
        System.out.println("mrrrrrr");
    }

    // Haz un metodo para que el gato coma, si le das pescado comera,
    // si le das otra comidad lo rechazara.
    void comer(String comida) {
        if (comida.equals("pescado")) {
            System.out.println("que rico!!!, gracias!!!");
        } else {
            System.out.println("no quiero!!!, que feo!!!");
        }
    }

    // Poner a pelear a dos gatos, solo se pelean si son machos
    void pelear(Gato rival) {
        if (this.sexo.equals("hembra")) {
             System.out.println("no me gusta pelear, paz y amor!!!");
        } else {
            if (rival.getSexo().equals("hembra")) {
                System.out.println("no me gusta pelear, paz y amor!!!");
            } else {
                System.out.println("te voy a partir la madre!!!");
            }
        }
    }

}
