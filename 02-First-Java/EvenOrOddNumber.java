//1. Write a program to print whether a number is even or odd, also take input from the user.
import java.util.Scanner;
public class EvenOrOddNumber{
    public static void main(String [] args){
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the First Number :");
        int num1 = sc.nextInt();
       
        evenOrODD(num1);
        sc.close();
    }

    static void evenOrODD(int num1){
        if(num1 >0){
            System.out.println("POSITIVE :");
        if(num1 % 2 == 0 ){
            System.out.println(num1+" Even Number");
        }
        else if(num1 ==0){
            System.out.println(" 0 ZERO");
        }
        else if(num1 % 2 !=0){
            System.out.println(num1+" Odd Number Number");
        }
        else{
            System.out.println(num1+" Please Enter The Valid Input");
        }
    }else{
        System.out.println("NEGITIVE :");
        if(num1 % 2 == 0 ){
            System.out.println(num1+" Even Number");
        }
        else if(num1 ==0){
            System.out.println(" 0 ZERO");
        }
        else if(num1 % 2 !=0){
            System.out.println(num1+" Odd Number Number");
        }
        else{
            System.out.println(num1+" Please Enter The Valid Input");
        }
    }

    }
} 