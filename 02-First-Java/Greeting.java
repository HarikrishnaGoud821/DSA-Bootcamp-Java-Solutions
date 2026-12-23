/*2. Take name as input and print a greeting message for that particular name.
 */
import java.util.Scanner;

public class Greeting {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Name :");
        String  name = sc.next();
        greetings(name);
        sc.close();
    }
    static void greetings(String name){
        System.out.println("Good Morning 🙏 "+name);

    }
    
}
