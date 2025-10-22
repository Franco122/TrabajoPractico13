public class Fish extends Animal {
    public Fish(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void hacerSonido() {
        System.out.println(nombre + " hace burbujas: blub blub...");
    }

    public void nadar() {
        System.out.println(nombre + " está nadando en el acuario.");
    }
}
