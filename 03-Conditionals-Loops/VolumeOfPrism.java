/*
15. Volume Of Prism  
*/
import java.util.Scanner;
public class VolumeOfPrism{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Base :");
        double base = sc.nextDouble();
        System.out.print("Enter the Height :");
        double height = sc.nextDouble();
        volume(base,height);
        sc.close();
    }
    public static void volume(double base,double height){
        double volume = base * height;
        System.out.printf("Volume of Prism %.2f:",volume);
    }
}