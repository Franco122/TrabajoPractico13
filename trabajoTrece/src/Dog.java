public class Dog extends Animal {
    public Dog(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void hacerSonido() {
        System.out.println(nombre + " dice: ¡Guau guau!");
    }

    public void correr() {
        System.out.println(nombre + " está corriendo felizmente por el patio.");
    }

}