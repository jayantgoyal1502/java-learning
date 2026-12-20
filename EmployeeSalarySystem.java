class Employee{
    String name;
    double salary;
    Employee(String name, double salary){
        this.name = name;
        this.salary = salary;
    }
    double calculateBonus(){
        double bonus = salary * 0.05;
        return bonus;
    }
    void displayDetails(){
        System.out.println("Name : "+ name);
        System.out.println("Salary : "+salary);
    }
}

class Developer extends Employee{
    String programmingLanguage;
    Developer(String name, double salary, String programmingLanguage){
        super(name, salary);
        this.programmingLanguage = programmingLanguage;
    }
    @Override
    double calculateBonus(){
        double bonus = salary * 0.15;
        return bonus;
    }
    @Override
    void displayDetails(){
        System.out.println("Name : "+ name);
        System.out.println("Salary : "+salary);
        System.out.println("Programming Language : "+ programmingLanguage);
    }
}

public class EmployeeSalarySystem{
    public static void main(String[] args){
        Employee e = new Developer("Rahul", 50000, "Java");
        System.out.println("Bonus : " + e.calculateBonus());
        e.displayDetails();
    }
}