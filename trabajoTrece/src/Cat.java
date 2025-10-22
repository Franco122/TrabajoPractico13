public class Cat extends Animal {
    public Cat(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void hacerSonido() {
        System.out.println(nombre + " dice: ¡Miau!");
    }

    public void aranhar() {
        System.out.println(nombre + " está arañando el sillón.");
    }
}
