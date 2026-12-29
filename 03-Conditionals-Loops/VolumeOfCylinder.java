/*
16. Volume Of Cylinder
 */
import java.util.Scanner;

public class VolumeOfCylinder{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Radius :");
        double radius =sc.nextDouble();
        System.out.print("Enter the Height :");
        double height =sc.nextDouble();
        volume(radius,height);
        sc.close();
    }
    public static void volume(double radius,double height){
        final double pi = Math.PI;
        double volume =pi * radius * radius * height;
        System.out.printf("Volume OF Cylinder :%.2f",volume);
    }
}