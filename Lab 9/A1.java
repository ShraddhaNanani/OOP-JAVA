/*
    Declare a class called Student having following data members:id_no, 
no_of_subjects_registered, subject_code, subject_credits, grade_obtained and spi. 
Define constructor and calculate_spi methods. Define main to instantiate an array for 
objects of class student to process data of n students 
*/

import java.util.Scanner;

class Student {
    long id;
    int number_of_subject_registered;
    String subject_code[] = new String[number_of_subject_registered];
    int subject_credits[] = new int[number_of_subject_registered];
    char grad_obtained[] = new char[number_of_subject_registered];
    double spi;

    Student(long id, int number_of_subject_registered, String[] subject_code, int[] subject_credits,
            char[] grad_obtained) {
        this.id = id;
        this.number_of_subject_registered = number_of_subject_registered;
        this.subject_code = subject_code;
        this.subject_credits = subject_credits;
        this.grad_obtained = grad_obtained;
    }

    void calculate_spi() {
        double total_marks = 0;

        for (int i = 0; i < number_of_subject_registered; i++) {
            total_marks += subject_credits[i] * 10;
        }

        double obtain_marks = 0;

        for (int i = 0; i < number_of_subject_registered; i++) {
            if (grad_obtained[i] == 'A') {
                obtain_marks += subject_credits[i] * 10;
            } else if (grad_obtained[i] == 'B') {
                obtain_marks += subject_credits[i] * 9;
            } else if (grad_obtained[i] == 'C') {
                obtain_marks += subject_credits[i] * 8;
            } else if (grad_obtained[i] == 'D') {
                obtain_marks += subject_credits[i] * 4;
            } else if (grad_obtained[i] == 'F') {
                obtain_marks += subject_credits[i] * 0;
            }
        }

        spi = obtain_marks * 10 / total_marks;
    }

    void displayStudentDetails() {
        System.out.println("<--- Student Details --->");
        System.out.println("Student ID: " + id);
        System.out.println("Number of subjects registered: " + number_of_subject_registered);
        System.out.println("Subject Codes: ");
        for (int i = 0; i < number_of_subject_registered; i++) {
            System.out.print(subject_code[i] + " ");
        }
        System.out.println();
        System.out.print("Subject Credits: ");
        for (int i = 0; i < number_of_subject_registered; i++) {
            System.out.print(subject_credits[i] + " ");
        }
        System.out.println();
        System.out.println("Grades Obtained: ");
        for (int i = 0; i < number_of_subject_registered; i++) {
            System.out.print(grad_obtained[i] + " ");
        }
        System.out.println();
        System.out.println("SPI: " + spi);
        System.out.println();
    }
}

public class A1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of students: ");
        int total_students = sc.nextInt();
        
        Student[] s1 = new Student[total_students];

        for (int i = 0; i < total_students; i++) {
            System.out.println("Enter details of student " + (i + 1) + ": ");
            System.out.print("Enter ID: ");
            long id = sc.nextLong();
            System.out.print("Enter number of subjects registered: ");
            int number_of_subject_registered = sc.nextInt();
            String subject_code[] = new String[number_of_subject_registered];
            int subject_credits[] = new int[number_of_subject_registered];
            char grad_obtained[] = new char[number_of_subject_registered];

            for (int j = 0; j < number_of_subject_registered; j++) {
                System.out.print("Enter subject code " + (j + 1) + ": ");
                subject_code[j] = sc.next();
                System.out.print("Enter subject credits " + (j + 1) + ": ");
                subject_credits[j] = sc.nextInt();
                System.out.print("Enter grade obtained " + (j + 1) + ": ");
                grad_obtained[j] = sc.next().charAt(0);
            }
            s1[i] = new Student(id, number_of_subject_registered, subject_code,
            subject_credits, grad_obtained);

        }
        for (int i = 0; i < total_students; i++) {
            s1[i].calculate_spi();
            s1[i].displayStudentDetails();
        }
    }
}
