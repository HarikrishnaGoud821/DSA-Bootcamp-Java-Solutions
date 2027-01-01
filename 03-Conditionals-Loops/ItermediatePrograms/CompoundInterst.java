/*

11. Compound Interest Java Program
 */
package ItermediatePrograms;

import java.util.Scanner;

public class CompoundInterst{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Principal Amount :");
        double amount = sc.nextDouble();
        System.out.print("Enter the Time Period :");
        double timePeriod = sc.nextDouble();
        System.out.print("Enter the Rate Of Interst :");
        double rateOfInterst =sc.nextDouble();
        compoundInterst(amount,timePeriod,rateOfInterst);
        sc.close();

    }
    public static void compoundInterst(double amount,double timePeriod,double rateOfInterst){
        double finalAmount =amount *(Math.pow((1+rateOfInterst/100),timePeriod));
        double compountInterst = finalAmount - amount; 
        System.out.print("COMPOUND INTERST :"+compountInterst);
    }
}