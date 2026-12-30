/*
2. Calculate Electricity Bill
Units consumed	Rate per unit
First 100 units	₹1.50
Next 100 units (101–200)	₹2.50
Next 100 units (201–300)	₹4.00
Above 300 units	            ₹6.00
*/
package ItermediatePrograms;

import java.util.Scanner;

public class ElectricityBill {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Units :");
        double units = sc.nextDouble();
        bill(units);
        sc.close();
    }
    public static void bill(double units){
        double bill = 0;
    
        if(units < 0){
            System.out.print("Inivalid Units.");
            return;
        }
        else if(units <= 100){
            bill = units * 1.50; 
        }else if(units <= 200 ){
            bill =150 + (units-100) * 2.50;
        }else if( units <=300){
            bill =400+(units-200) * 4.00;
        }else if(units > 300){
            bill = 800+(units -300) * 6.00;
        }
        else{
            System.out.print("ELSE LOOP EXECUTED");
        }
System.out.printf("Total Bill : %.2f",bill);
    }
}
