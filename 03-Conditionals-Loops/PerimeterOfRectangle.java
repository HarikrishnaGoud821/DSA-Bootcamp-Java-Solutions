/*
11. Perimeter Of Rectangle  2(l+b)
 */
import java.util.Scanner;

public class PerimeterOfRectangle{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Length :");
        double length = sc.nextDouble();
        System.out.print("Enter the Breadth :");
        double breadth =sc.nextDouble();
        perimeter(length,breadth);
        sc.close();
    }
    public static void perimeter(double length,double breadth){
        double perimeter =2*(length + breadth);
        System.out.printf("Perimeter Of Rectangle :%.2f",perimeter);

    }
}
