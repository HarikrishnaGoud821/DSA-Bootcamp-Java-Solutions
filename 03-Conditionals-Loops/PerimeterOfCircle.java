/*Perimeter Of Circle
 */
import java.util.Scanner;
public class PerimeterOfCircle {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the radies :");
        double radius =sc.nextDouble();
        perimeter(radius);
        sc.close();

    }
    public static void perimeter(double radies){
        final double pi = Math.PI;
        double perimeter =2 * pi * radies;
        System.out.printf("Perimeter :%.2f",perimeter);

    }
    
}
