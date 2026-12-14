package poo;

public class Perro extends Animal {

    private String raza;

    public Perro(Sexo s, String r) {
        super(s);
        raza = r;
    }

    public Perro(Sexo s) {
        super(s);
        raza = "Bulldog";
    }

    public Perro(String r) {
        super(Sexo.HEMBRA);
        raza = r;
    }

    public String toString() {
        return super.toString()
                + "Raza: "
                + this.raza + "\n**************\n";
    }
    
    ///
    public void ladra(){
        System.out.println("Wau wauuuu");
    }

    

}
