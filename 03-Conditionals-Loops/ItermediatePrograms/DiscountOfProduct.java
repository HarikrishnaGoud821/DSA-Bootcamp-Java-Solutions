/*
4. Calculate Discount Of Product
 */
package ItermediatePrograms;

import java.util.Scanner;

public class DiscountOfProduct{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number Of Products :");
        int noOfProducts = sc.nextInt();
        System.out.print("Enter the Product Prize :");
        double productPrizeOnTag = sc.nextDouble();
        discount(noOfProducts,productPrizeOnTag);
        sc.close();
    }
    public static void discount(int noOfProducts,double productPrizeOnTag){
        double bill =0;
        int discount =0;
        double totalPrizeBeforeDiscount =productPrizeOnTag * noOfProducts;

        if(noOfProducts == 0){
            System.out.print("NO DISCOUNT ");
        }
        else if(noOfProducts == 1){
            discount =10;
            bill = noOfProducts*(productPrizeOnTag-(productPrizeOnTag * discount)/100);
        }
        else if(noOfProducts == 2){
            discount =15;
            bill = noOfProducts*(productPrizeOnTag-(productPrizeOnTag * discount)/100);
        }
        else if(noOfProducts == 3){
            discount =20;
         bill = noOfProducts*(productPrizeOnTag-(productPrizeOnTag * discount)/100);
        }
        else if(noOfProducts > 3){
            discount =30;
            bill = noOfProducts*(productPrizeOnTag-(productPrizeOnTag * discount)/100);
        }else{
            System.out.print("Please Enter the No Of Products.");
        }

        System.out.printf(
    "Bill Before Discount : %.2f%n"+
    "BILL After Discount  : %.2f%n"+
    "Discount             : %d%%%n"+
    "No Of Products       : %d%n"+
    "Product Prize On Tag : %.2f%n"+
    "Saving               : %.2f%n",
    totalPrizeBeforeDiscount,bill,discount,
    noOfProducts,productPrizeOnTag,totalPrizeBeforeDiscount-bill
);

    }

}