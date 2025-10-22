public class Animal {
    // Atributos
    protected String nombre;
    protected int edad;

    // Constructores

    public Animal(String nombre, int edad){
        this.nombre = nombre;
        this.edad = edad;
    }

    // Metodos
    public void hacerSonido(){
        System.out.println("El animal hace un sonido");
    }

    public String mostrarInfo(){
        return "El nombre es: " + nombre + " Y la edad es: " + edad;
    }
}

