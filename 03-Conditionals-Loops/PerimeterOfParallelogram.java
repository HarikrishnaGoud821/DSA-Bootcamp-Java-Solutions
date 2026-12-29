/*
10. Perimeter Of Parallelogram  
 */
import java.util.Scanner;

public class PerimeterOfParallelogram{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Base :");
        double base = sc.nextDouble();
        System.out.print("Enter the Side :");
        double side = sc.nextDouble();
        perimeter(base,side);
        sc.close();

    }
    public static void perimeter(double base,double side){
        double perimeter = 2 *(base + side);
        System.out.printf("PERIMETER OF PARLLOGRAM :%.2f",perimeter);

    }
}