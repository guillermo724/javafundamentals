package datastructures;
public class Main {

    public static void main(String[] args) {
        // array de enteros con capacidad para 2000
        int[] numbers = new int[2000];
        String[] names = new String[2000];

        // array con valores iniciales
        int[] ages = {23, 233, 1, 23};

        // número de elementos del array
        System.out.println(ages.length);

        // la variable i sustituye a los índices 0, 1, 2 y 3
        for (int i = 0; i < ages.length; i++) {
            System.out.println(ages[i]);
        }
    }
}