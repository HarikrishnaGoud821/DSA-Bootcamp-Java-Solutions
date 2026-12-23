//1. Write a program to print whether a number is even or odd, also take input from the user.
import java.util.Scanner;
public class EvenOrOddNumber{
    public static void main(String [] args){
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the First Number :");
        int num1 = sc.nextInt();
        System.out.print("Enter the Secound Number :");
        int num2 = sc.nextInt();
        if(num1>=num2){
            System.out.println(num1+" Greatest Number");
        }else{
            System.out.println(num2+" Gratest Number");
        }
    }

} 