/*5. Take 2 numbers as input and print the largest number.

 */
import java.util.Scanner;
public class LargestNumber {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the First Number :");
        int num1 = sc.nextInt();
        System.out.print("Enter the Secount Number :");
        int num2 = sc.nextInt();
        largest(num1,num2);
        sc.close();
    }
    static void largest(int num1,int num2){
        
        if(num1 > num2){
            System.out.println("LARGEST NUMBER IS : "+num1);
        }else if(num1 == num2){
            System.out.println("BOTH NUMBERS ARE SAME "+num1);
        }
        else{
            System.out.println("LARGEST NUMBER IS : "+num2);
        }
    }
}
    

