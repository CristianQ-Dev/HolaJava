
package Extras;

import Poo.Clases;
import Poo.Persona;
import java.util.Scanner;
//import Poo.*;


/**
 *
 * @author crist
 */
public class Extras {
    
    static String GlobalName = "Fernando";
    
    public static void main(String[] args) {
        ///Extras
        
        
        //null
        
       String name = "Cristian";
       name = "";
        if (name != null) {
            System.out.println(name.toLowerCase());
        }
        
        
        //import
        new Persona("Cristian", 4, "3");
        new Clases();
        
        
        //Scanner
        var Scanner = new Scanner(System.in);
        
        System.out.println("Introduce tu edad: ");
        
        var age = Scanner.nextInt();
        System.out.println("Tu edad es:" + age);
        
        
        // Scope: Variables globales y locles
        
        
        test();
        
        //static
        
        
    }
    
    
    public static void test(){
        System.out.println(GlobalName);
    
    }
}
