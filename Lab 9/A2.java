/*
    Write a Java program to create a class called Employee with methods called work() and 
getSalary(). Create a subclass called HRManager that overrides the work() method and 
adds a new method called addEmployee().
*/

import java.util.Scanner;

class Employee{
    String name;
    Double salary;
    String work;

    Employee(String name, Double salary, String work){
        this.name = name;
        this.salary = salary;
        this.work = work;
    }

    void work(){
        System.out.println("Name = "+name);
        System.out.println("Work = "+work);
    }

    void getSalary(){
        System.out.println("Name = "+name);
        System.out.println("Salary = "+salary);
    }
}

class HRManager extends Employee{
    
    HRManager(String name, Double salary, String work){
        super(name, salary, work); 
    }  
    
    Employee addEmployee(){
        Scanner sc = new Scanner(System.in);
        System.out.println("<---Enter employee details to add--->");
        System.out.println("Enter Employee Name: ");
        String emp_name = sc.nextLine();
        System.out.println("Enter Employee Salary: ");
        Double emp_salary = sc.nextDouble();
        System.out.println("Enter Employee Work: ");
        sc.nextLine();
        String emp_work = sc.nextLine();

        Employee emp = new Employee(emp_name, emp_salary, emp_work);

        return emp;
    }

    void work(){
        System.out.println("HR Manager Name = "+name);
        System.out.println("HR Manager Work = "+work);
    }
}
public class A2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter HR manager Name: ");
        String name = sc.nextLine();
        System.out.println("Enter HR manager Salary: ");
        Double salary = sc.nextDouble();
        sc.nextLine();
        System.out.println("Enter HR manager Work: ");
        String work = sc.nextLine();

        HRManager hr = new HRManager(name, salary, work);
        
        Employee emp = hr.addEmployee();

        System.out.println("\n<---HR Manager Details--->");
        hr.work();
        hr.getSalary();

        System.out.println("\n<---New Employee Details--->");
        emp.work();
        emp.getSalary();
    }
}
