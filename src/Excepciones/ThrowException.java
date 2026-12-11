package Excepciones;

public class ThrowException {

    public void checkAge(int age) throws IllegalArgumentException {
        if (age < 18) {
            throw new IllegalArgumentException("Tienes que ser mayor de edad");
        } else {
            System.out.println("Es mayor de edad");
        }
    }

    public void checkScore(int score) throws CustomExcepcion {
        if (score < 0 || score > 100) {
            throw new CustomExcepcion("La puntuación debe estar en 0 y 100");
        } else {
            System.out.println("Puntuación válida: " + score);
        }
    }
}