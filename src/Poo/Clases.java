
package Poo;

/**
 *
 * @author crist
 */
public class Clases {
    public static void main(String[] args) {
        //Clases
        
        var Person = new Persona("Cristian", -22, "1234567A");
        
//        Person.name = "Cristian";
//        Person.age = 22;
        
        Person.sayHello();
        System.out.println(Person.getId());
        
        Person.setAge(22);
        System.out.println(Person.getAge());
//        Person.name = "Cristian Quiñones";
//        System.out.println(Person.name);
        
        
//        var Person2 = new Persona("Fernando", 33);
//        
//        Person2.sayHello();
//        Person2.name = "Fernando Cabezas";
//        System.out.println(Person2.name);
//        
    }
}

