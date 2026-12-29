/*
13. Perimeter Of Rhombus
 */
import java.util.Scanner;

public class PerimeterOfRhombus{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the side :");
        Double side = sc.nextDouble();
        perimeter(side);
        sc.close();
    }
    public static void perimeter(double side){
        double perimeter = 4 * side;
        System.out.printf("Perimeter Of Rhombus :%.2f",perimeter);
    }
}