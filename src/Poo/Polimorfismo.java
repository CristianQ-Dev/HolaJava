
package Poo;

/**
 *
 * @author crist
 */
public class Polimorfismo {
    public static void main(String[] args) {
        //Polimorfismo
        
        // - polimorfismo por herencia(sobrescritura)
        var animal = new Animal();
        animal.soud();
        
        var dog = new Dog();
        dog.soud();
        
        // polimorfismo por sobrecarga (sobrecarga de métodos)
        
        var calculadora = new Calculadora();
        System.out.println(calculadora.Sum(3, 5));
        System.out.println(calculadora.sum(2.3, 3.3));
    }
    
    
    // - polimorfismo por herencia(sobrescritura)
    public static class Animal{
        public void soud(){
            System.out.println("Algún sonido");
        }
    }
    
    
    public static class Dog extends Animal{

        @Override
        public void soud() {
            System.out.println("Guau");
        }
    
    }

    // polimorfismo por sobrecarga (sobrecarga de métodos)
    public static class Calculadora {

        public int Sum(int a, int b) {
            return a + b;

        }

        public double sum(double a, double b) {
            return a + b;
        }

        public int Sum(int a, int b, int c) {
            return a + b + c;

        }
    }
}
