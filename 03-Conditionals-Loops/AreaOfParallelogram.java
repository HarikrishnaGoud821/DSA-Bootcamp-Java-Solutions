/*5. Area Of Parallelogram

 */
import java.util.Scanner;
public class AreaOfParallelogram {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Breadth :");
        double breadth = sc.nextDouble();
        System.out.print("Enter the Height :");
        double height = sc.nextDouble();
        areaOfParallelogram(breadth,height);
        sc.close();
    }
    static void areaOfParallelogram(double breadth,double height){
        double areaOfParallelogram =breadth*height;
        System.out.printf("AREA OF PARALLEGROM :%.2f",areaOfParallelogram);

    }
}
