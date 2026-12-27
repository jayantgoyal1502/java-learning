class Employee {
    String name;
    int id;
    static int employeeCount = 0;
    Employee(String name, int id ){
        this.name = name;
        this.id = id;
        employeeCount = employeeCount+1;
    }
    void displayDetails(){
        System.out.println("Name: "+ name + ", ID: "+ id);
    }

    static void displayEmployeeCount(){
        System.out.println("Total Employees: "+ employeeCount);
    }
}

public class EmployeeCounter{
    public static void main(String[] args){
        Employee e1 = new Employee("Jayant", 101);
        Employee e2 = new Employee("Rahul", 102);
        Employee e3 = new Employee("Amit", 103);
        e1.displayDetails();
        e2.displayDetails();
        e3.displayDetails();
        Employee.displayEmployeeCount();
    }
}