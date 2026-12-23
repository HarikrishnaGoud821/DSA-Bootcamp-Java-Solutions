/*
9. To find Armstrong Number between two given number.

*/
import java.util.Scanner;
public class ArmstrongNumbersBetweenTwoNumbers {
    public static void main(String [] args){
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the First Number :");
        int num1 = sc.nextInt();
        System.out.print("Enter the Secound Number :");
        int num2 = sc.nextInt();
        amstrong(num1,num2);
        sc.close();
    }
    static void amstrong(int num1,int num2){
        for(int i = num1;i<=num2;i++){
            
            String num =String.valueOf(i);
            int length =num.length();
            int temp = i;
            int sum = 0;

            while(temp > 0){
                int digit = temp % 10;
                sum +=(int) Math.pow(digit,length);
                temp = temp/10;
            }
            if (sum == i) {
    System.out.print(i +" ");
}
        }
        
    }
    
}
