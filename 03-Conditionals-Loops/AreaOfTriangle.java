/*2. Area Of Triangle
 */
import java.util.Scanner;
public class AreaOfTriangle {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Base :");
        double base = sc.nextDouble();
        System.out.print("Enter the Height :");
        double height  = sc.nextDouble();
        areaOfTriangle(base,height);
           sc.close();
    }
    static void areaOfTriangle(double base,double height){
        double areaOfTriangle  =(base*height)/2;
        System.out.print("AREA OF TROANGLE :"+areaOfTriangle);
    }
    
}
