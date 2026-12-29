/*
26. Addition Of Two Numbers

*/import java.util.Scanner;

public class AdditionOftwoNumbers{
    public static void main(String [] args){
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the First Number :");
        int firstNum = sc.nextInt();
        System.out.print("Enter the Secound Number ");
        int secoundNum = sc.nextInt();
        int result = addition(firstNum,secoundNum);
        System.out.print("Sum :"+result);
        sc.close();
    }
    public static int addition(int num1,int num2){
        int sum = num1 + num2;
        return sum;
    }
}