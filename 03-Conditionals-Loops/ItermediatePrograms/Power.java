package ItermediatePrograms;

import java.util.Scanner;

public class Power {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Base :");
        int base = sc.nextInt();
        System.out.print("Enter the Expontional :");
        int expontional = sc.nextInt();
        power(base,expontional);
        sc.close();

    }
    public static void power(int base,int expontional){
        int power =1;
        for (int i =0;i<expontional;i++){
            power *=base;
        }
        System.out.printf("Equation : %d^%d = %d%n", base, expontional, power);
    }
}
