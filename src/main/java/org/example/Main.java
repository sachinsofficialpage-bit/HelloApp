package org.example;



public class Helloworld4 {
    public static void main(String[] args) {

        // If no arguments
        if (args.length == 0) {
            System.out.println("Hello! No arguments provided.");
        }
        else {
            System.out.print("Hello ");

            // Print all arguments
            for (int i = 0; i < args.length; i++) {
                System.out.print(args[i] + " ");
            }

            System.out.println();
        }
    }
}