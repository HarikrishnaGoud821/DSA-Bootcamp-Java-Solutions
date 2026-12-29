/*
21. Fibonacci Series In Java Programs
 */
import java.util.Scanner;

public class FibonacciSeries {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number :");
        int num = sc.nextInt();
        fibo(num);
        sc.close();
    }
    public static void fibo(int num){
        int first =0;
        int secound =1;
        int count =0;
    
        while(num > count){
            System.out.print(first+" ");
            int temp =first + secound;
            first =secound;
            secound =temp;
            count++;
            
        }

    }
}
