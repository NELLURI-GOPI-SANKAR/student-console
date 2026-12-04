
package com.example;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Student> students = new ArrayList<>();

        System.out.println("===== Student Management System =====");

        while (true) {
        	
        	for (Student student : students) {
                System.out.println(student);
            }

            System.out.print("\nEnter student name (or exit): ");
            String name = sc.nextLine();

            if (name.equalsIgnoreCase("exit")) {
                break;
            }

            System.out.print("Enter roll number: ");
            int rollNumber = Integer.parseInt(sc.nextLine());

            students.add(new Student(name, rollNumber));

            System.out.println("Student added successfully!");
        }

        System.out.println("\n===== Student Details =====");
        
        for (Student student : students) {
            System.out.println(student);
        }

        sc.close();
    }
}
