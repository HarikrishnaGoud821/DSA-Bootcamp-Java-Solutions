/*1. Area Of Circle Java Program
 */
import java.util.Scanner;
public class AreaOfCircle {
    public static void main(String [] args){

 Scanner sc = new Scanner(System.in);
 System.out.print("Enter the Radias :");
 double radias = sc.nextDouble();
 areaOfCircle(radias);
 sc.close();
    }
    static void areaOfCircle(double radias){
        final double pi = Math.PI;
        double area = pi*radias*radias;
        System.out.printf("Radias :%.2f",area);

    }
}
