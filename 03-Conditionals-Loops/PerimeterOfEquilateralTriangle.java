/*
9. Perimeter Of Equilateral Triangle
 */
import java.util.Scanner;

public class PerimeterOfEquilateralTriangle{
    public static void main(String [] args){
       Scanner sc = new Scanner(System.in);
        System.out.print("Enter the First Side :");
        double s1 =sc.nextDouble();
        perimeter(s1);
        sc.close();

    }
    public static void perimeter(double side){
        
        double perimeter =3*side;
        System.out.printf("Perimeter :%.2f",perimeter);

    }
}