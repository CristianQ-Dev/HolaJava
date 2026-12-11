package Poo;

/**
 *
 * @author crist
 */
public class Abstracion {

    public static void main(String[] args) {
        //Abstracta

        // - clase abstracta
        var dog = new Dog();
        dog.sleep();
        dog.soud();

        var cat = new Cat();
        cat.sleep();
        cat.soud();

        //- Interface
    }

    // - clase abstracta
    public static abstract class Animal {

        public void sleep() {
            System.out.println("El animal esta durmiendo");
        }

        public abstract void soud();
    }

    public static class Dog extends Animal {

        @Override
        public void soud() {
            System.out.println("Guau");
        }

    }

    public static class Cat extends Animal {

        @Override
        public void sleep() {
            super.sleep();
        }

        @Override
        public void soud() {
            System.out.println("Miau");
        }

    }

    //- Interface
    public interface Flying {

        void fly();
    }

    public static class Bird extends Animal implements Flying{

        @Override
        public void soud() {
            System.out.println("Pio pio");
        }

        public void fly() {
            System.out.println("El pájaro vuela");
        }
    }

    public static class Bat extends Animal implements Flying  {

        @Override
        public void soud() {
            System.out.println("Pio pio");
        }

        public void fly() {
            System.out.println("El murciélago vuela");
        }
    }
}
