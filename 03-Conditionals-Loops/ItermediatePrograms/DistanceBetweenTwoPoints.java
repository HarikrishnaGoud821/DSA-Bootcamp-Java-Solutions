/*
5. Calculate Distance Between Two Points
*/
package ItermediatePrograms;

import java.util.Scanner;

public class DistanceBetweenTwoPoints{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Firest point :");
        double point1 = sc.nextDouble();
        System.out.print("Enter the Secound Point :");
        double point2 =sc.nextDouble();
        differenceBetweenPoints(point1,point2);
        sc.close();
    }
public static void differenceBetweenPoints(double point1,double point2){
    double diff = 0;
    if(point1 >= point2){
        diff = point1-point2;
    }else{
        diff = point2-point1;
    }
    System.out.printf("Difference Between Two Points :%.2f",diff);
}
}