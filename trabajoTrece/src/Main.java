public class Main {
    public static void main(String[] args) {
        Veterinaria vet = new Veterinaria();

        Dog perro = new Dog("Firulais", 3);
        Cat gato = new Cat("Misu", 2);
        Bird pajaro = new Bird("Piolín", 1);
        Fish pez = new Fish("Nemo", 1);

        vet.agregarAnimal(perro);
        vet.agregarAnimal(gato);
        vet.agregarAnimal(pajaro);
        vet.agregarAnimal(pez);


        vet.mostrarAnimales();


        perro.correr();
        gato.aranhar();
        pajaro.volar();
        pez.nadar();
    }
}