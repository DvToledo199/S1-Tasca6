package nivel2.ejercicio1;

public class Main {
    public static void main(String[] args) {

        Person person = new Person("Joe", "Doe", 30);
        String text = "Hello generics";
        int number = 42;

        GenericMethods genericMethods = new GenericMethods();
        genericMethods.printElements(text, person, number);

    }
}
