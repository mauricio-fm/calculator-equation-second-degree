package com.equation2degree;

import java.util.Scanner;

public class SecondDegreeEquation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the value of 'A' -> ");
        double a = scanner.nextDouble();

        System.out.print("Enter the value of 'D' -> ");
        double b = scanner.nextDouble();

        System.out.print("Enter the value of 'C'' -> ");
        double c = scanner.nextDouble();

        double deltaValue = discoverDelta(a, b, c);

        System.out.println("The delta value is -> " + deltaValue);

        double[] roots = calculateRoots(a, b, deltaValue);

        // If there is no symbol before the coefficients, the number is positive; if there is a "-", it is negative.
        System.out.println("The complete equation is -> " + a + "x² " + b + "x " + c + " = 0");
        
        if (roots.length == 2) {
            System.out.println("x1 = " + roots[0]);
            System.out.println("x2 = " + roots[1]);
        } else if (roots.length == 1) {
            System.out.println("x = " + roots[0]);
        }

    }

    public static double[] calculateRoots(double a, double b, double deltaValue) {
        if (deltaValue < 0) {
            System.out.println("No real root");
            return new double[0];
        }

        double raiz = Math.sqrt(deltaValue);
        double x1 = (-b + raiz) / (2 * a);
        double x2 = (-b - raiz) / (2 * a);

        if (deltaValue == 0) {
            return new double[]{x1};
        }

        return new double[]{x1, x2};
    }

    public static double discoverDelta(double a, double b, double c) {
        return b * b - 4 * a * c;
    }
}
