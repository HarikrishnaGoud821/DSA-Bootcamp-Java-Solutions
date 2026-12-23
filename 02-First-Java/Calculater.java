/*4. Take in two numbers and an operator (+, -, *, /) and calculate the value.
(Use if conditions)
 */
import java.util.Scanner;
public class Calculater {
    public static void main(String [] args){
        Scanner sc  = new Scanner(System.in);
        System.out.print("Enter the Number :");
        double num1 = sc.nextDouble();
        System.out.println("Enter the Operater :");
        char operator =sc.next().charAt(0);
        System.out.print("Enter the Secount Number :");
        double num2 = sc.nextDouble();
        if(operator == '+' ){
            addition(num1,num2);
        }else if(operator == '-'){
            subtract(num1,num2);
        }else if(operator == '*'){
            multipulaction(num1,num2);
        }else if(operator == '/'){
            division(num1,num2);
        }
        else{
            System.out.println("✖️ Invalid valid Operation.");
        }
        sc.close();

    }

    static void addition(double num1,double num2){
        double addition =num1 + num2;
        System.out.println("Addition : "+addition);
    }
    static void subtract(double num1,double num2){
        double subtract = num1 - num2;
        System.out.println("Subtraction : "+subtract);

    }
    static void multipulaction(double num1,double num2){
        double multiplaction = num1 * num2;
        System.out.println("Multiplaction : "+multiplaction);
    }
    static void division(double num1,double num2){
        if(num2 == 0){
            System.out.println("NOT DIVISIBLE BY ZERO.");
        }else{
        double division =num1 / num2;
        System.out.println("Division : "+division);
        }
    }
}
