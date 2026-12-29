/*
7. Area Of Equilateral Triangle
 */
import java.util.Scanner;
public class AreaOfEquilateralTriangle {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Side :");
        double side =sc.nextDouble();
        area(side);
        sc.close();

    }
    public static void area(double side){
        double area = (Math.sqrt(3)/4)*(side * side);
        System.out.printf("AREA OF EQUALITERAL TRIANGLE :%.2f",area);
    }

    
}
