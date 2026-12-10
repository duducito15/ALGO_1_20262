package poo;

public class Cubo {
    // Atributos
    int capacidad; // capacidad maxima en litros
    int contenido; // contenido actual en litros

    // Constructor
    Cubo(int c) {
        this.capacidad = c;
    }

    // metodos getter
    int getCapacidad() {
        return this.capacidad;
    }

    int getContenido() {
        return this.contenido;
    }

    // metodos setter
    void setContenido(int litros) {
        this.contenido = litros;
    }

    // otros metodos
    void vacio() {
        this.contenido = 0;
    }

    void lleno() {
        this.contenido = this.capacidad;
    }

    void pinta() {
        for (int nivel = this.capacidad; nivel > 0; nivel--) {
            if (this.contenido >= nivel) {
                System.out.println("#~~~~#");
            } else {
                System.out.println("#    #");
            }
        }
        System.out.println("######");
    }

    void vuelcaEn(Cubo destino) {
        int libres = destino.getCapacidad() - destino.getContenido();

        if (libres > 0) {
            if (this.contenido <= libres) {
                destino.setContenido(destino.getContenido()+this.contenido);
                this.vacio();
            } else {
                this.contenido = this.contenido - libres;
                destino.lleno();
            }
        }
    }
}
