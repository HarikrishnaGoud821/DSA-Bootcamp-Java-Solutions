import java.util.Scanner;

public class  LargestNumberUntilZero{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number:");
       
        int num = sc.nextInt();

         int largest =num;
        while(num != 0){
            if(num >= largest){
                largest =num;
            }
            System.out.print("Enter the Number:");
            num  = sc.nextInt(); 
        
        }
        System.out.print("Largest  :"+largest);
        sc.close();
    }

}