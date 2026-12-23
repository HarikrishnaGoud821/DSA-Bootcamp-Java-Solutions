/*3. Area Of Rectangle Program 
 */
import java.util.Scanner;
public class AreaOfRectangle {
    public static void main (String [] Args){
        Scanner sc  = new Scanner(System.in);
        System.out.print("Enter the Length :");
        double length  = sc.nextDouble();
        System.out.print("Enter the Breath :");
        double breath =sc.nextDouble();
        areaOfRectangle(length,breath);
        sc.close(); 

    }
    static void areaOfRectangle(double length,double breath){
        double areaOfRectangle =length*breath;
        System.out.println("AREA OF RECTANGLE :"+areaOfRectangle);
    }
    
}
