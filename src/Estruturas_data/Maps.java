
package Estruturas_data;

import java.util.HashMap;

/**
 *
 * @author crist
 */
public class Maps {
    public static void main(String[] args) {
        //Maps
        //Declaración y creación
        var surnames = new HashMap<String, String>();
        HashMap<String, String> names = new HashMap<>();
        var numbers = new HashMap<Integer, String>();
        
        //Tamaño
        System.out.println(names.size());
        
         //Añadir elmentos
         names.put("Cristian", "Cristian@gmail.com");
         names.put("Paco", "Paco@gmail.com");
         names.put("Frenando", "Fernando@gmail.com");
         System.out.println(names.size());
         System.out.println(names);
         
          //acceder a los elementos
         System.out.println( names.get("Cristian"));
         System.out.println( names.get("Felipe"));
         
         //Verificar elementos
          System.out.println( names.containsKey("Cristian"));
         System.out.println( names.containsKey("Felipe"));
         
          System.out.println( names.containsValue("Cristian@gmail.com"));
         System.out.println( names.containsValue("Felipe"));
         
         
         //Eliminar elementos
         System.out.println(names.remove("Cristian"));
         System.out.println(names.remove("Paco"));
         
         System.out.println(names);
         
         //Limpiar HashMap
         names.clear();
         System.out.println(names);
         
         //Modificar un elemento
         names.put("Fernando", "Fernando@gmail.com");
         System.out.println(names);
         
         names.put("Fernando", "Fernando123@gmail.com");
         System.out.println(names);
         
         names.put("Cristian", "Cristian@gmail.com");// añade valores
         System.out.println(names);
         
         names.replace("Cristian", "Cristian123@gmail.com"); //Remplaza valores si existe
         System.out.println(names);
         
   
         
         names.putIfAbsent("Cristian", "Cristian123@gmail.com"); //Solo o añade si no existe
         System.out.println(names);
         
         System.out.println(names.isEmpty());
         
         System.out.println(names.values());
    }
}
