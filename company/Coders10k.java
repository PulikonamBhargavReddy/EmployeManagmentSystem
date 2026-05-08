package com.company;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Coders10k {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Employee> empList = new ArrayList<>();

        System.out.println("Enter Number of Employees:");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            System.out.println("Enter Employee ID:");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Employee Name:");
            String name = sc.nextLine();

            System.out.println("Enter Salary:");
            double salary = sc.nextDouble();
            sc.nextLine();

            System.out.println("Enter Programming Language:");
            String language = sc.nextLine();

            Employee emp = new Developer(id, name, salary, language);

            empList.add(emp);
        }

        System.out.println("\n===== Employee List =====");

        for (Employee e : empList) {

            e.displayDetails();

            System.out.println(
                    "Bonus: " +
                    ((Bonus) e).calculateBonus());

            System.out.println("-------------");
        }

        Collections.sort(empList, new SalaryComparator());

        System.out.println("\n===== Sorted by Salary =====");

        for (Employee e : empList) {

            e.displayDetails();

            System.out.println(
                    "Bonus: " +
                    ((Bonus) e).calculateBonus());

            System.out.println("-------------");
        }

        sc.close();
    }
}