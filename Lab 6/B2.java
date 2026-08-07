import java.util.Scanner;

class Employee{
    String name;
    String job_title;
    double salary;

    Employee(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Name = ");
        name = sc.nextLine();

        System.out.print("Enter job_title = ");
        job_title = sc.nextLine();

        System.out.print("Enter salary = ");
        salary = sc.nextDouble();
    }

    void calculateSalary(){
        System.out.println("Annual salary = "+(salary*12));
    }

    void updateSalary(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter new Salary = ");
        salary = sc.nextDouble();
    }

    void displaySalary(){
        System.out.println();
        System.out.println("Name = "+name);
        System.out.println("Job Title = "+job_title);
        System.out.println("Salary = "+salary);
        System.out.println();
    }
}

public class B2 {
    public static void main(String[] args){
        Employee employee = new Employee();

        employee.displaySalary();
        employee.calculateSalary();
        employee.updateSalary();
        employee.displaySalary();
    }
}
