/*7. To calculate Fibonacci Series up to n numbers.

 */
import java.util.Scanner;
public class Fibonacci {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number :");
        int num = sc.nextInt();
        fibonacci(num);
        sc.close();

    }
    static void fibonacci(int num){
        int first =0;
        int secound=1;
        int sum =0;
        int count =0;
            
        System.out.print(first+",");
        System.out.print(secound);

        
        while(count < num){
            
            int temp = first + secound;
            first = secound;
            secound = temp;
            sum = first + secound;
            System.out.print(","+secound );
            count++; 
        }
        System.out.println();
        System.out.print("Fibonacci Serice Sum :"+sum);
    }
}
