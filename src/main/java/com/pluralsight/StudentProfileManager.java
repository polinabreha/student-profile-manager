package com.pluralsight;


import java.util.Scanner;

public class StudentProfileManager {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Student student1 = new Student("Malic", 34567654);
        Student student2 = new Student("Anna", 2346542);
        Student student3 = new Student("Marc", 90846353);

        System.out.print("What student to you want to see?(1,2,3)");
        int userInput = scanner.nextInt();
        scanner.nextLine();


        if (userInput == 1) {
            System.out.println("------BEFORE------");
            System.out.println(student1.getProfile());
            student1.withdraw();
            student1.updateGpa(0.1);
            System.out.println("------AFTER------");
            System.out.println(student1.getProfile());
        }else if (userInput == 2) {

            System.out.println("------BEFORE------");
            System.out.println(student2.getProfile());
            student2.enroll();
            student2.updateGpa(3.8);
            student2.addCourse();
            student2.addCourse();
            student2.addCourse();
            student2.dropCourse();
            System.out.println("------AFTER------");
            System.out.println(student2.getProfile());
        }else if (userInput == 3) {
            System.out.println("------BEFORE------");
            System.out.println(student3.getProfile());
            student3.enroll();
            student3.updateGpa(2.4);
            student3.addCourse();
            student3.addCourse();
            student3.dropCourse();
            student3.addCourse();
            System.out.println("------AFTER------");
            System.out.println(student3.getProfile());
        }else{
            System.out.println("Invalid input");
        }






    }
}
