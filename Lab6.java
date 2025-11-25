//Kristopher Michael J Nanna

import java.util.Scanner;

public class Lab6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //ask user for height
        System.out.print("Enter the height of the triangle: ");
        int height = input.nextInt();

        //increasing part of the triangle
        for (int i = 1; i <= height; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println(); //move to next line
        }

        //decreasing part of the triangle
        for (int i = height - 1; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println(); //move to next line
        }

        System.out.println("End of program!");
    }

	}


