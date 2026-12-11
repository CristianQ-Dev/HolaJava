
package Poo;

/**
 *
 * @author crist
 */
public class Persona {
    //Atributos
    private String name;
    int age;
    final private String id;
    
    //Constructor
    public Persona(String name, int age, String id){
      this.name = name;
      this.setAge(age);
      this.id = id;
    }

    public int getAge() {
        return age;
    }
    
    //geteers
    public String getId() {
        return id;
    }

    
    
    //seteers
    public void setAge(int age){
        if (age > 0) {
            this.age = age;
        }else{
            System.out.println("Edad no validad");
        }
    }
    
    //Comportamientos - Métodos
    public void sayHello(){
        System.out.println("Hola, soy " + name + " tengo " + age +  " años y mi id es " + id);
    }
    
    
    
    
}
