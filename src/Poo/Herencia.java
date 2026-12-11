package Poo;

/**
 *
 * @author crist
 */
public class Herencia {

    public static void main(String[] args) {
        //Herencia

        var animal = new Animal("Mi animal");
        animal.eat();
        
        var dog = new Dog("Bruno");
        dog.eat();
        
        
        var cat = new Cat("Lucia");
        cat.eat();
        
        
        var bird = new Bird("TEX");
        bird.eat();
        bird.fly();
        
    }

    public static class Animal {

        String name;

        public Animal(String name) {
            this.name = name;
        }
   
        public void eat() {
            System.out.println("El animal con nombre " + name + " está comiendo");
        }
    }

    public static class Dog extends Animal {

        public Dog(String name) {
            super(name);
        }

        @Override
        public void eat() {
            super.eat(); 
        }

        
//        public void eat() {
//            
//            System.out.println("El perro con nombre " + name + " está comiendo");
//        }

    }

    public static class Cat extends Animal{

        public Cat(String name) {
            super(name);
        }

    }
    
    public static class Bird extends Animal {

        public Bird(String name) {
            super(name);
        }

        public void fly() {
            System.out.println("Está Volando");
        }
        
    }

}
