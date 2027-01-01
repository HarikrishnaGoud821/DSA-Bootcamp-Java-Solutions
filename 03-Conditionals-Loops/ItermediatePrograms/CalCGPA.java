/*
10. Calculate CGPA Java Program
 */
package ItermediatePrograms;
import java.util.Scanner;
public class CalCGPA{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("MAX Marks :");
        double totalMarks = sc.nextDouble();
        System.out.print("Enter the Obtained Marks : ");
        double marksObtained = sc.nextDouble();
        cgpa(totalMarks,marksObtained);
        sc.close();
    }
    public static void cgpa(double totalMarks,double marksObtained){
        if(totalMarks<0 ||marksObtained<0 || marksObtained >totalMarks){
            return ;
        }
        double percent = (marksObtained/totalMarks)*100;
        int cgpa;
        if(percent >= 90){
            cgpa =10;
            System.out.print(" Grade : O  - CGPA :"+cgpa );
        }
        else if(percent >= 80){
            cgpa =9;
            System.out.print(" Grade : A+  - CGPA :"+cgpa );
        }
        else if (percent >= 70){
            cgpa =8;
            System.out.print(" Grade : A  - CGPA :"+cgpa );
        }
        else if(percent >= 60){
            cgpa =7;
            System.out.print(" Grade : B+  - CGPA :"+cgpa );
        }
        else if (percent >= 50){
            cgpa =6;
            System.out.print(" Grade : B  - CGPA :"+cgpa );
        }
        else if (percent >= 40){
            cgpa =5;
            System.out.print(" Grade : C  - CGPA :"+cgpa );
        }else{
            cgpa =0;
            System.out.print(" Grade : F  - CGPA :"+cgpa );
        }

    }
}