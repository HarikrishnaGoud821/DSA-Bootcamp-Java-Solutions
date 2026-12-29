
/*
20. Total Surface Area Of Cube
*/import java.util.Scanner;

public class TotalSurfaceArea{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Side :");
        double side = sc.nextDouble();
        totalSurfaceArea(side);
        sc.close();
    }
    public static void totalSurfaceArea(double side){
        double totalSurfaceArea = 6*side*side;
        System.out.printf("TotalSurfaceArea of Cube :%.2f",totalSurfaceArea);

    }
}