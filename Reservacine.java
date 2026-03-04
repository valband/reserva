package reservacine;
import java.util.Scanner;
/**
 *
 * @author User
 */
public class Reservacine {

   
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        
        int[][] asientos = new int[3][4];
        
        System.out.println("Ingrese la fila del asiento a reservar (0 a 2):");
        int f = sc.nextInt();
        
        System.out.println("Ingrese la columna del asiento a reservar (0 a 3):");
        int c = sc.nextInt();
        
        asientos[f][c] = 1;
        
        System.out.println("Estado de la sala:");
        
        for (int i = 0; i <= 2; i++) {
            for (int j = 0; j <= 3; j++) {
                System.out.print(asientos[i][j] + " ");
            }
            System.out.println(); 
        }
        
        sc.close();
    }
    
}
