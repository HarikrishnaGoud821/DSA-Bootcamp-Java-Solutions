/*
6. Calculate Commission Percentage
*/
package ItermediatePrograms;

import java.util.Scanner;

public class CommissionPercentage {
    public static void main(String [] args){
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the Commition Ammount:");
    double commitionAmount = sc.nextDouble();
    System.out.print("Enter the total Ammount :");
    double totalAmount = sc.nextDouble();
    commitionPercentage(commitionAmount,totalAmount);
    sc.close();
    
}
public static void commitionPercentage(double commitionAmount,double totalAmount){
    double percentage =(commitionAmount/totalAmount)*100;
    System.out.printf(
        "Commition Percentage :%.2f%n"+
            "Total Amount :%.2f%n"+
            "Commition Amount :%.2f%n",
            percentage,totalAmount,commitionAmount
    );

}
}
