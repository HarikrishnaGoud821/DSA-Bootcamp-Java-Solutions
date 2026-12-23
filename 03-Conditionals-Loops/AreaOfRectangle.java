/*3. Area Of Rectangle Program 
 */
import java.util.Scanner;
public class AreaOfRectangle {
    public static void main (String [] Args){
        Scanner sc  = new Scanner(System.in);
        System.out.print("Enter the Length :");
        double length  = sc.nextDouble();
        System.out.print("Enter the Breadth :");
        double breadth =sc.nextDouble();
        areaOfRectangle(length,breadth);
        sc.close(); 

    }
    static void areaOfRectangle(double length,double breadth){
        double areaOfRectangle =length*breadth;
        System.out.println("AREA OF RECTANGLE :"+areaOfRectangle);
    }
    
}
