
package DataTypes;

/**
 *
 * @author crist
 */
public class DataTypes {
    public static void main(String[] args) {
        //Tipos de datos Primitivos
        
        //float, long y byte
        
        int myInt = 22;
        System.out.println(myInt);
        
        double myDouble = 1.76;
        System.out.println(myDouble);
        
        char myChar = 'C';
        System.out.println(myChar);
        
        boolean myBoolean = true;
        myBoolean = false;
        System.out.println(myBoolean);
        
        
        //No es un tipon de dato primitivo
        String myString = "Hello, Java";
        
        //Tipos de dats en tiempo de compilación
        
        System.out.println(myString.getClass().getSimpleName());
    }
}
