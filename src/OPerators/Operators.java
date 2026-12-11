
package OPerators;

/**
 *
 * @author crist
 */
public class Operators {
    
    public static void main(String[] args) {
        //OPeradores
        
        //Aritméticos
        System.out.println("Aritméticos");
        var a = 5;
        var b = 3;
        
        System.out.println(a+b);
        System.out.println(a-b);
        System.out.println(a*b);
        System.out.println(a/b);
        System.out.println(a%b);
        
        //Asignación
        System.out.println("Asignación");
        a = b;
        System.out.println(a);
        
        a = b * 2;
        System.out.println(a);
        
        a += 1; // a = a + 1
        System.out.println(a);
        
        a -= 1;
        System.out.println(a);
        
        a *= 2;
        System.out.println(a);
        
        a /= 2;
        System.out.println(a);
        
        a %= 2;
        System.out.println(a);
        
        //Comparación (Relacionales)
        System.out.println("Relacionales");
        System.out.println(a == b);
        System.out.println(a == 0);
        
        System.out.println(a != b);
        System.out.println(a > b);
        System.out.println(a < b);
        System.out.println(a >= b);
        System.out.println(a <= b);
        
        //Lógicos
        System.out.println("LÓGICOS");
        
        // Y (AND)
        System.out.println("AND");
        System.out.println(true && true);
        System.out.println(true && false);
        System.out.println(false && true);
        System.out.println(false && false);
        
        System.out.println(3>2 && 5 ==2);
        
        // O (OR)
        System.out.println("OR");
        System.out.println(true || true);
        System.out.println(true || false);
        System.out.println(false || true);
        System.out.println(false || false);
        
        System.out.println(3 > 2 || 5 == 2);
        
        //Negación NO (NOT)
        System.out.println("NOT");
        
        System.out.println(!true);
        System.out.println(!false);
        
        System.out.println(!(3 > 2) || 5 == 2);
        
        
        //Unarios
        System.out.println("Unarios");
        
        System.out.println(+b);
        System.out.println(-b);
        System.out.println(++b);
        System.out.println(b++);
        System.out.println(b);
        System.out.println(--b);
        System.out.println(b--);
        
        b++;
        System.out.println(b);
        
    }
}
