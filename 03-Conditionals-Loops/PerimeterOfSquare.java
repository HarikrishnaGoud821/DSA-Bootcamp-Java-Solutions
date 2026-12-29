/*
Perimeter Of Square (4a)
*/
import java.util.Scanner;

public class PerimeterOfSquare{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Side :");
        double side = sc.nextDouble();
        perimeter(side);
        sc.close();
    }
    public static void perimeter(double side){
        double perimeter = 4 * side;
        System.out.printf("Perimeter Of Square :%.2f",perimeter);
    }
}