package poo;

public class PruebaCubo {
    public static void main(String[] args) {
        Cubo peque = new Cubo(2);
        Cubo grande = new Cubo(7);

        System.out.println("Cubo pequeño: \n");
        peque.pinta();

        System.out.println("Cubo grande: \n");
        grande.pinta();

        System.out.println("Llena cubo pequeño: \n");
        peque.lleno();
        peque.pinta();

        System.out.println("\nVaciamos el contenido de pequeño a grande.\n");
        peque.vuelcaEn(grande);

         System.out.println("Cubo pequeño: \n");
        peque.pinta();

        System.out.println("Cubo grande: \n");
        grande.pinta();

    }
}
