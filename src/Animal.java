public class Animal {

    //Atributos
    protected String nombre;

    //Constructor Vacio
    public Animal() {
    }

    //Constructor
    public Animal(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void hacerSonido() {
        System.out.println("Sonido genérico");
    }
}
