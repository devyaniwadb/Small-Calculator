package project;

import java.util.Scanner;

public class SmallCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        do {
            System.out.println("enter 1 for addition:");
            System.out.println("enter 2 for subtraction:");
            System.out.println("enter 3 for multiplication:");
            System.out.println("enter 4 for division:");
            System.out.println("enter 5 for exit:");
            n = sc.nextInt();
            switch (n) {
                case 1 -> {
                    System.out.println("enter first number:");
                    int num1 = sc.nextInt();
                    System.out.println("enter second number:");
                    int num2 = sc.nextInt();
                    System.out.println("addition:" + (num1 + num2));
                }
                case 2 -> {
                    System.out.println("enter first number:");
                    int num1 = sc.nextInt();
                    System.out.println("enter second number:");
                    int num2 = sc.nextInt();
                    System.out.println("subtraction :" + (num1 - num2));
                }
                case 3 -> {
                    System.out.println("enter first number:");
                    int num1 = sc.nextInt();
                    System.out.println("enter second number:");
                    int num2 = sc.nextInt();
                    System.out.println("multiplication:" + (num1 * num2));
                }
                case 4 -> {

                    System.out.println("enter first number:");
                    int num1 = sc.nextInt();
                    System.out.println("enter second number:");
                    int num2 = sc.nextInt();
                    if (num2 == 0) System.out.println("not defined!");
                    else System.out.println("division :" + (num1 / num2));
                }
                case 5 -> {
                    System.exit(0);
                }
                default -> {
                    System.out.println("enter valid number");
                }
            }
        }while(true);
    }
}
