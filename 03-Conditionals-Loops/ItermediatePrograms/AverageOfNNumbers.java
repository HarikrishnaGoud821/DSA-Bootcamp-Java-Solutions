/*
3. Calculate Average Of N Numbers
 */
package ItermediatePrograms;
import java.util.Scanner;

public class AverageOfNNumbers{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number (0 - n)");
        int num = sc.nextInt();
        avg(num);
        sc.close();
    
    }
    public static void avg(int num){
        int sum = 0;
        int count =1;
        int avg =0;
        for(int i = 1;i<=num;i++){
            sum +=i;
            count++;
            avg =sum/count;
        }
        System.out.printf("AVERAGE OF N NUMBERS :%.2f",avg);

    }
}