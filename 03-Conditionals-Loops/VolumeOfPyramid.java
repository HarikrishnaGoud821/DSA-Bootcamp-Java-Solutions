/*18. Volume Of Pyramid
 */
import java.util.Scanner;
public class VolumeOfPyramid{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Base :");
        double base  = sc.nextDouble();
        System.out.print("Enter the Height :");
        double height =  sc.nextDouble();
        volume(base,height);
        sc.close();
    }
    public static void volume(double base,double height){
        double volume = (base * height)/3;
        System.out.printf("Volume of Pyramid :%.2f",volume);
        
    }
}