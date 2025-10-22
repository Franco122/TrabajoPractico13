public class Bird extends Animal {
    public Bird(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void hacerSonido() {
        System.out.println(nombre + " canta: ¡Pío pío!");
    }

    public void volar() {
        System.out.println(nombre + " está volando por el cielo.");
    }
}