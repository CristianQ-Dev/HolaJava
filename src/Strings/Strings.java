package Strings;

/**
 *
 * @author crist
 */
public class Strings {

    public static void main(String[] args) {

        // Cadenas de texto
        String name = "Cristian";

        var surname = new String("Quiñones");
        //Operaciónes Básicas

        //Concatenación
        System.out.println(name + " " + surname);
        
        //longitud
        
        System.out.println(name.length());
        
        //Obtener Caracter
        System.out.println(name.charAt(name.length() - 1));
        
        //SubCadena
        System.out.println(name.substring(4));
        System.out.println(name.substring(1,2));
        
        //Mayúsculas y Minusculas
        System.out.println(name.toUpperCase());
        System.out.println(name.toLowerCase());
        
        System.out.println(name);
        
        name = name.toUpperCase();
        
        System.out.println(name);
        
        //Comprovar si contiene
        System.out.println("Hello, java".contains("Cristian"));
        System.out.println("Hello, java".toUpperCase().contains("AVA"));
        
        
        //Comparación
        System.out.println(name == "Cristian");
        System.out.println(name.equals("cristian"));
        System.out.println(name.equalsIgnoreCase("cristian"));
        
        
        var a = "Cristian";
        var b = "Cristian";
        var c = new String("Cristian");
        
        System.out.println(a == b);
        System.out.println(a == c);
        System.out.println(a.equals(c));
        
        
        //Trim
        System.out.println("  Hello, me llamo Cristian  ".trim());
        
        //Remplace
        System.out.println("  Hello, me llamo Cristian  ".replace(" ", ""));
        System.out.println("  Hello, me llamo Cristian  ".trim().replace("Cristian", "Fernando"));
        
        //Format
        var age = 22;
        System.out.println(String.format("Hola, %s. Tengo %f", name, age));
    }
}
