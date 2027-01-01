/*
8. Calculate Depreciation of Value
*/

package ItermediatePrograms;

import java.util.Scanner;

public class DepreciationOfValue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the Original Value :");
        double originalValue = sc.nextDouble();

        System.out.print("Enter the Depreciation Rate :");
        double rate = sc.nextDouble();

        System.out.print("Enter the Number of Years :");
        int years = sc.nextInt();

        depreciation(originalValue, rate, years);

        sc.close();
    }

    public static void depreciation(double originalValue, double rate, int years) {

        if (originalValue < 0 || rate < 0 || rate > 100 || years < 0) {
            System.out.println("Invalid Input");
            return;
        }

        double currentValue = originalValue;

        for (int i = 0; i < years; i++) {
            double depreciationAmount = (currentValue * rate) / 100;
            currentValue -= depreciationAmount;
        }

        System.out.printf(
            "Original Value     : %.2f%n" +
            "Depreciation Rate  : %.2f%%%n" +
            "Number of Years    : %d%n" +
            "Final Value        : %.2f%n" +
            "Total Depreciation : %.2f%n",
            originalValue, rate, years,
            currentValue, originalValue - currentValue
        );
    }
}