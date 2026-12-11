
package Estruturas_data;

import java.util.ArrayList;

/**
 *
 * @author crist
 */
public class List {

    public static void main(String[] args) {
        //List
        //Declaración y creación
        ArrayList<String> names = new ArrayList<>();
        var numbers = new ArrayList<Integer>();
        
        
        
        //Tamaño
        System.out.println(names.size());
        
        //Añadir elmentos
        names.add("Cristian");
        names.add("Quiñones");
        names.add("Paco");
        System.out.println(names.size());
        
        
        //acceder a los elementos 
        
        System.out.println(names.get(1));
        //System.out.println(names.getFirst());  primero
        //System.out.println(names.getLast());   ultimo
        
       
        //Mosificar
        System.out.println(names.get(2));
        names.set(2, "Cristiangmail.com");
        System.out.println(names.get(2));
        
        //Eliminar
        names.remove(2);
        //System.out.println(names.get(2)); :Error
        System.out.println(names.size());
        
        //Buscar elementos
        
        System.out.println(names);
        
        System.out.println(names.contains("Cristiangmail.com"));
        System.out.println(names.contains("Cristian"));
        
        //Limpiar ArrsyList
        names.add("Fernando");
        System.out.println(names);
        names.clear();
        System.out.println(names);
        System.out.println(names.size());
        
        
    }
}
