import java.util.Scanner;

public class  AdditionUntilUserEnterzero{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number:");
       
        int num = sc.nextInt();
         int sum = 0;
        while(num != 0){
            sum += num;
            System.out.print("Enter the Number:");
            num  = sc.nextInt(); 
        
        }
        System.out.print("Sum :"+sum);
        sc.close();
    }

}