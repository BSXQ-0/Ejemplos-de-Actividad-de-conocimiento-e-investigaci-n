public class Gato extends Animal {

    //Constructor vacio
    public Gato(){
    }

    //Constructor
    public Gato(String nombre) {
        super(nombre);
    }

    @Override
    public void hacerSonido() {
        System.out.println("Miau");
    }

}