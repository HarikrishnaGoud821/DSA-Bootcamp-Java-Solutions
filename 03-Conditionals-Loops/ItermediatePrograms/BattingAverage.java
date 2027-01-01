
package ItermediatePrograms;

import java.util.Scanner;

public class BattingAverage{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number Of Runs : ");
        int runs =sc.nextInt();
        System.out.print("Enter the No Of Innings : ");
        int noOfInnings = sc.nextInt();
        System.out.print("Enter the No Of Not Outs :");
        int noOfNotOuts = sc.nextInt();
        average(runs,noOfInnings,noOfNotOuts);
        sc.close();

    }
    public static void average(int runs,int noOfInnings,int noOfNotOuts){
        int dismissal =noOfInnings - noOfNotOuts;
        double avg = (double) runs /dismissal;
        System.out.print("Average : "+avg);
    }
}