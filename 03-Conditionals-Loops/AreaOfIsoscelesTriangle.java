/*
4. Area Of Isosceles Triangle 

 */
import java.util.Scanner;
public class AreaOfIsoscelesTriangle {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Side :");
        double side = sc.nextDouble();
        System.out.print("Enter the Base :");
        double base = sc.nextDouble();
        areaOfIsoscelesTringle(side,base);
        sc.close();
    }
    static void areaOfIsoscelesTringle(double side,double base){
       double areaOfIsoscelesTringle =(base/4)*Math.sqrt(4*side*side-base*base);
       System.out.printf("Area Of Isosceles Tringle :%.2f",areaOfIsoscelesTringle);
    }
}
