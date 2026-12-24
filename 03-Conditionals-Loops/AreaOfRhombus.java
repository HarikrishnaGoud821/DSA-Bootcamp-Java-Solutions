/*6. Area Of Rhombus 
 */

import java.util.Scanner;

public class AreaOfRhombus{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the First Diagonal :");
        double diagonal1 = sc.nextDouble();
        System.out.print("Enter the Second Diagonal :");
        double diagonal2 = sc.nextDouble();
        areaOfRhombus(diagonal1,diagonal2);
        sc.close();

    }
    static void areaOfRhombus(double d1,double d2){
        double area =(d1*d2)/2;
        System.out.printf("AREA OF RHOMBUS :%.2f",area);
    }
}