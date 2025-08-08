package com.file;

import java.util.Scanner;

public class KeyboardInput {
	
	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        System.out.println("Your name is: " + name);

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        System.out.println("Your age is: " + age);

        System.out.print("Enter your salary: ");
        double salary = scanner.nextDouble();
        System.out.println("Your salary is: " + salary);
        
        scanner.close();
    }

}
