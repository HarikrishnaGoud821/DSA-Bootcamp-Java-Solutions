/*6. Input currency in rupees and output in USD.
 */
import java.util.Scanner;

public class RupeesToDollers {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Rupees :");
        double rupees = sc.nextInt();
        rupeesToDollers(rupees);
        sc.close();
    }
    static void rupeesToDollers(double num){
        final double doller = 0.011;
        double rupeesToDoller = num * doller; 
        System.out.print("RUPESS :"+num+" -> "+rupeesToDoller+" Dollers");

    }
}
