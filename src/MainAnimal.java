public class MainAnimal {
    public static void main(String[] args) {

        // Creo un array de tipo Animal
        Animal[] animales = new Animal[3];

        // Asigno objetos Perro y Gato
        animales[0] = new Perro();
        animales[1] = new Gato();
        animales[2] = new Perro();

        // POLIMORFISMO: cada objeto ejecuta su propio metodo sobrescrito
        for (Animal a : animales) {
            a.hacerSonido();   // Se llama al metodo correspondiente según el tipo real del objeto
        }
    }
}
