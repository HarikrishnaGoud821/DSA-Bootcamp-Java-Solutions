package ItermediatePrograms;

import java.util.Scanner;

public class AverageMarks{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Total Marks Obtained :");
        int obtainedMarks = sc.nextInt();
        System.out.print("Enter the Subjects :");
        int noOfSubjects = sc.nextInt();
        avg(obtainedMarks,noOfSubjects);
        sc.close();
    }
    public static void avg(int obtainedMarks,int noOfSubjects){
        double avg =(double) obtainedMarks / noOfSubjects;
        System.out.printf("Average Marks %.2f%n",avg);
    }
}