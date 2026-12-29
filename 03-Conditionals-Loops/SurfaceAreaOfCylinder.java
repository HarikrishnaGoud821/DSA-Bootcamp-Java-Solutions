
/*
19. Curved Surface Area Of Cylinder
*/import java.util.Scanner;

public class SurfaceAreaOfCylinder {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Radius :");
        double radius = sc.nextDouble();
        System.out.print("Enter the Height :");
        double height = sc.nextDouble();
        surfaceArea(radius,height);
        sc.close();
    }
    public static void surfaceArea(double radius,double height){
        final double pi = Math.PI;
        double surfaceArea =2*pi*radius*height;
        System.out.printf("Surface Area OF Cylinder :%.2f",surfaceArea);

    }
}
