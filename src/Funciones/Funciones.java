package Funciones;

import java.util.ArrayList;
import java.util.Arrays;

/**
 *
 * @author crist
 */
public class Funciones {

    public static void main(String[] args) {
        //funciones

        for (int index = 0; index < 5; index++) {
            sedEmail();

        }

        //...
        sedEmail();
        sedEmailToUser("Cristian@gmail.com");
        sedEmailToUser("Cristian@gmail.com", "Cristian");

        var user = new ArrayList<String>(Arrays.asList("Cristian", "Fernanado"));
        sedEmailToUser(user);

        var State = sedEmailWhithState("Cristian@gmail.com");
        System.out.println(State);

        System.out.println(sedEmailWhithState(""));

    }

    //funciones sin parametros
    public static void sedEmail() {
        System.out.println("Se envia a email");
    }

    // funciones con parametros
    public static void sedEmailToUser(String email) {
        System.out.println("Se envia a email a: " + email);
    }

    //SOBRE CARGA
    public static void sedEmailToUser(String email, String name) {
        System.out.println("Se envia a email a: " + name + " (" + email + ")");
    }

    public static void sedEmailToUser(ArrayList<String> emails) {
        for (String email : emails) {
            System.out.println("Se envia a email a: " + email);
        }
    }

    // funciones con retornos
    public static boolean sedEmailWhithState(String email) {

        if (email.isEmpty()) {
            return false;
        }
        System.out.println("Se envia a email a: " + email);
        return true;
    }

}
