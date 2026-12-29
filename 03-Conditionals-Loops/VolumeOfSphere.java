/*
17. Volume Of Sphere
 */
import java.util.Scanner;
public class VolumeOfSphere{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Radius :");
        double radius =sc.nextDouble();
        volume(radius);
        sc.close();
    }
    public static void volume(double radius){
        final double pi =Math.PI;
        double volume =4*(pi*radius*radius*radius)/3;
        System.out.printf("Volume Of Sphere :%.2f",volume);
        
    }
}