/*3. Write a program to input principal, time, and rate (P, T, R) from the user and find Simple Interest.
 */
import java.util.Scanner;
public class SimpleInterest {
    public static void main(String [] args){
        Scanner sc =new Scanner(System.in);
        System.out.print(" Enter the Principal Amount : " );
        double principal = sc.nextDouble();
        System.out.print(" Enter the Time : ");
        double time = sc.nextDouble();
        System.out.print(" Enter the Rate of Interest : ");
        double interest = sc.nextDouble();
        simpleInterest(principal,time,interest);
        sc.close();
        

    }
    static void simpleInterest(double p,double t,double r){
        double simpleInterest = (p * t * r)/100;
        System.out.print("Simple Interst : "+simpleInterest);
    }
    
}
