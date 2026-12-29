/*
1. Factorial Program In Java
 */
package ItermediatePrograms;

import java.util.Scanner;
public class Factorial{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number :");
        int num = sc.nextInt();
        int fact = fact(num);
        System.out.print("Factorial :"+fact);
        sc.close();
    }
    public static int fact(int num){
       if(num == 0 || num ==1) return 1;
       
       return num*fact(num-1);
        
        
    }
}