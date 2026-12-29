/*
[Subtract the Product and Sum of Digits of an Integer]
 */
import java.util.Scanner;

public class SubtractTheProfuctAndSum{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number :");
        int num = sc.nextInt();
        subtractProductAndSum(num);
        sc.close();
    }
    public static void subtractProductAndSum(int num){
        int sum =0;
        int product =1;
        while(num != 0){
            int digit = num % 10;
            sum += digit;
            product *=digit;
            num =num/10;
        }
        System.out.print(sum);
        System.out.print(product);
        System.out.print(product+"-"+sum +"="+(product-sum));
    }
}