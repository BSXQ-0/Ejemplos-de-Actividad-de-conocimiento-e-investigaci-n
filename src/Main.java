//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner teclado = new Scanner(System.in);
    String nombre;

    System.out.println("Escribir el nombre de la mascota");
    nombre = teclado.next();
    Animal ani = new Gato(nombre);

    System.out.println("El nombre de tu mascota es: "+ani.getNombre());
    ani.hacerSonido();

}
