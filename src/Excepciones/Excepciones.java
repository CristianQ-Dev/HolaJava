package Excepciones;

/**
 *
 * @author crist
 */
public class Excepciones {

    public static void main(String[] args) {
        //Exepciones

        
        // Manejo de exepciones
        // Cactrar Exepciones
        
        // try - catch 
         try {

            var result = 10 / 0;
            System.out.println(result);

        } catch (ArithmeticException e) {
            System.out.println("Error: " + e);
        }

        
        
        
        // try - catch (con múltiples catch)
        
        try {

            var result = 10 / 5;
            System.out.println(result);
            
            var name = "Cristian";
            name = null;
            System.out.println("name: " + name.toUpperCase());

        } catch (ArithmeticException e) {
            System.out.println("Cuidado con dividir al que no puedes: " + e);
        }catch(NullPointerException e){
            System.out.println("Ha ocurrido un null pointer mítico!");
        }catch(Exception e){
            System.out.println("Se ha producido un error inesperado");
        }
        
        //finally
        
        try {

            var result = 10 / 0;
            System.out.println(result);

        } catch (ArithmeticException e) {
            System.out.println("Error: " + e);
        }finally{
            System.out.println("Fin del bloque try - catch");
        }
        
        
        //Throw
        var throwExcepcion = new ThrowException();
        
        
//        try {
//            
//            throwExepcion.chekAge(15);
////        System.out.println(throwExepcion);
//        } catch (IllegalArgumentException e) {
//            System.out.println("Error revisando la edad: " + e.getMessage());
//        }
 


        // Excepción Personaizada
        
        try {
           throwExcepcion.checkScore(450);
        } catch (CustomExcepcion e) {
            System.out.println("Error revisaondo la puntuación: " + e.getMessage());
        } 




        System.out.println("fin");


        
    }
}
