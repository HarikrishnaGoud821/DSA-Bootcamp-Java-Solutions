/*
14. Volume Of Cone Java Program   
*/

import java.util.Scanner;

public class VolumeOfCone{
public static void main(String [] args){
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the Radius :");
    double radius = sc.nextDouble();
    System.out.print("Enter the Height :");
    double height = sc.nextDouble();
    volume(radius,height);
    sc.close();
}
public static void volume(double radius,double height){
    final double pi= Math.PI;
    double volume = (pi * radius * radius * height)/3;
    System.out.printf("Volume Of Cone :%.2f",volume);

}
}