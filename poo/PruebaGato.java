package poo;

public class PruebaGato {
    public static void main(String[] args) {
        Gato inti = new Gato("negro","egipcio", "macho",6, 4, 2.5);
        Gato daneri = new Gato("amarilla","mestiza","hembra", 5, 4, 5.0);
        Gato marco = new Gato("plomo", "chusco", "macho", 3, 3, 3.0);

        System.out.println("Hola gatito");
        inti.maulla();
        System.out.println("Como tus croquetas");
        inti.comer("croquetas");
        System.out.println("Disculpa, toma tu pescado");
        inti.comer("pescado");
        System.out.println("------------------");
        inti.pelear(marco);
        inti.pelear(daneri);
    }
}
