/*

13. Sum Of N Numbers

*/
package ItermediatePrograms;

import java.util.Scanner;

public class SumOfNNumbers{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number Of Elements :");
        int num = sc.nextInt();
        sum(num,sc);
        sc.close();
    }
    public static void sum(int num,Scanner sc){
    
        double sum =0;
        for(int i = 1;i<=num;i++){
            System.out.print("Enter the Number "+i+"  :");
            sum += sc.nextDouble();
        }
        System.out.printf("SUM : %.2f%n", sum);
        
    }
}