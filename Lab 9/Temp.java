/*
    Write a Java program to create a class called Employee with methods called work() and 
getSalary(). Create a subclass called HRManager that overrides the work() method and 
adds a new method called addEmployee().
*/
class Employee{
    String Name;
    String Work;
    Double Salary;

    Employee(String Name,String work,Double Salary){
        this.Name=Name;
        this.Work=work;
        this.Salary=Salary;
    }

    void work(){
        System.out.println("Employee name is"+this.Name);
        System.out.println("Employee work is"+this.Work);
    }

    void getSalary(){
        System.out.println("Employee salary is "+this.Salary);
    }
}

class HrManager extends Employee{

    void work(){
        System.out.print("HrManager is Working");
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

        Employee emp=new Employee(emp_name, emp_name, emp_salary);

        return emp;
    }
}
public class Temp {
    
}
