package poo;

public abstract class Animal {
    private Sexo sexo;

    public Animal() {
        this.sexo = sexo.MACHO;
    }

    public Animal(Sexo s) {
        this.sexo = s;
    }

    public Sexo getSexo(){
        return sexo;
    }

    public String toString(){
        return "Sexo: "+this.sexo + "\n";
    }

    public void duerme(){
        System.out.println("Zzzzzzz");
    }

    public void come(){
        System.out.println("¡Qué rico!!!");
    }
}
