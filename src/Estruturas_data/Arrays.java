package Estruturas_data;

/**
 *
 * @author crist
 */
public class Arrays {

    public static void main(String[] args) {

        //Arrays
        //Declaración y creación
        int[] numbers = new int[3];
        System.out.println(numbers);

        String[] names = {"Cristian", "Quiñones", "Paco"};
        System.out.println(names);

        //Acceso
        System.out.println(names[0]);
        System.out.println(numbers[0]);

        System.out.println((new String[3])[0]);

        //MOdificación
        numbers[0] = 1;
        numbers[1] = 10;

        System.out.println(numbers[0]);
        System.out.println(numbers[1]);
        System.out.println(numbers[2]);

        //numbers[3] = 2; es un erro
        System.out.println(names[2]);
        names[2] = "Cristaian@gmail.com";
        System.out.println(names[2]);

        //limpieza
        System.out.println(names.length);
        names[2] = null;
        System.out.println(names[2]);
        System.out.println(names.length);

        // numbers[2] = null; :Error
        boolean[] booleans = new boolean[5];
        System.out.println(booleans[4]);
        
        

    }
}
