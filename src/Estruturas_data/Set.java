package Estruturas_data;

import java.util.HashSet;

/**
 *
 * @author crist
 */
public class Set {

    public static void main(String[] args) {
        //Set
        //Declaración y creación
        HashSet<String> names = new HashSet<>();
        var numbers = new HashSet<Integer>();

        //Tamaño
        System.out.println(names.size());

        //Añadir elmentos
        names.add("Cristian");
        names.add("Quiñones");
        names.add("Paco");
        names.add("Cristian@gmail.com");

        numbers.add(1);
        numbers.add(2);
        numbers.add(3);

        System.out.println(names.size());

        //acceder a los elementos 
        // System.out.println(names); No se puede ya que estas desordenados

        //Eliminar elementos
        names.remove("Cristian");
        System.out.println(names.size());

        //Buscar elementos
        System.out.println(names.contains("Cristian"));
        System.out.println(names.contains("Paco"));

        System.out.println(names);
        names.add("Quiñones");
        names.add("Quiñones");
        names.add("Quiñones");
        System.out.println(names);

        //Conjuntos
        //  names.addAll(numbers); error incompativilidad de datos
        var contries = new HashSet<String>();
        contries.add("Colombias");
        contries.add("España");
        contries.add("México");
        contries.add("Paco");

        names.addAll(contries);
        System.out.println(names);

        // names.removeAll(contries);
        System.out.println(names);

        names.retainAll(contries);
        System.out.println(names);

    }
}
