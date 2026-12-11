
package Bucles;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/**
 *
 * @author crist
 */
public class Bucles {
    public static void main(String[] args) {
        //Bucles
        
        //for - controlado por un contador
        for(int index = 0; index < 5; index++){
            System.out.println("Hola, Java.!");
            
        }
        
        
         String[] names = {"Cristian", "Quiñones", "Paco", "Felipe"};
         for (int i = 0; i < names.length; i++) {
             System.out.println(names[i]);
        }
        
         
         //for - each
         
        for(String name: names){
            System.out.println(name);
        }
        
        HashSet<Integer> numbers = new HashSet<>();
        
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
         numbers.add(4);
        numbers.add(5);
        numbers.add(6);
        
        for(Integer number: numbers){
            System.out.println(number);
        }
        
        HashMap<String, String> emails = new HashMap<>();
        
        emails.put("Cristian", "Cristian@gmail.com");
        emails.put("Paco", "Paco@gmail.com");
        emails.put("Frenando", "Fernando@gmail.com");
        
        for(Map.Entry<String, String> email: emails.entrySet()){
            System.out.println(email.getKey());
            System.out.println(email.getValue());
        }
        
        
        // while
        
        int index = 0;
        while(index < 5){
            System.out.println("Hola, Java..!");
            index++;
        }
        
        
         index = 0;
         boolean find = false;
         while(!find){
            System.out.println(names[index]);
             if (names[index].equals("Paco")) {
                 find = true;
             }
            index++;
        }
         
         
         //do - while
         
         
        index = 0;
         
         do{
          System.out.println("Hola, Java..!");
            index++;
        } while (index < 0);

        //Contrl de bucles
        //- break     ->   Rompe el bucle
        for (String name : names) {
            if (name.equals("Paco")) {
                break;
            }
            System.out.println(name);
        }
        
        // continue   -> fuersa la siguiente ejecución
         for(int i = 0; i < 5; i++){
             if (i == 3) {
                 continue;
             }
            System.out.println(i);
            
        }
        
        
    }

}

