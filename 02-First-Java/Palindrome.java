/*8. To find out whether the given String is Palindrome or not.
*/ 
import java.util.Scanner;
public class Palindrome {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number :");
        String num = sc.next();
        palindrome(num);
        sc.close();

    }
    static void palindrome(String num){
        int left =0;
        int right =num.length()-1; 
        boolean isPalindrom = true;
    while(left < right){
        if(num.charAt(left) == num.charAt(right)){
            isPalindrom =true;
            left++;
            right--;
        }else{
            isPalindrom =false;
            break;
        }
    }
    if(isPalindrom == true){
        System.out.println("PALINDROM ");
    }else{
    System.out.println("NOT A PALINDROM ");
    }
}
}
