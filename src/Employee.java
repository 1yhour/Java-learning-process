class EmployeeService {
    private String name;
    private int age;
    private double salary;
    private String department;
    
    public EmployeeService(String name , int age){
        this.name = name;
        this.age = age;
    }//constructor overloading
    public EmployeeService(String name , int age , String department){
        this (name , age);
        this.department = department;
    }
    public EmployeeService(String name, int age , String department , double salary){
        this (name , age ,department);  //constructor chaining
        this.salary = salary;
    }
    void display(){
        System.out.println("Name: "+name+", Age: "+age+", Department: " + department + ", Salary: "+salary);
    }
}
public class Employee{
    public static void main(String[] args) {
        EmployeeService employee = new EmployeeService("Alice",30,"Unknown");
        EmployeeService employee2 = new EmployeeService("BOB",25,"HR");
        EmployeeService employee3 = new EmployeeService("Charlie",35,"Engineering",7500);
        employee.display();
        employee2.display();
        employee3.display();
    }
}