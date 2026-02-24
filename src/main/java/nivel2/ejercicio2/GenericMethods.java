package nivel2.ejercicio2;

public class GenericMethods {

    public <T> void printAll(T... elements) {
        for (T element : elements) {
            System.out.println(element);
        }
    }

}
