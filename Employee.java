public class Employee{
    private String name;
    private int id;
    private double salary;

    Employee(String name, int id, double salary){
        this.name = name;
        this.id = id;
        if(salary >=0){
            this.salary = salary;
        }else{
            throw new IllegalArgumentException("Salary cannot be negative");
        }
        
    }
    void displayDetails(){
        System.out.println("Employee Details : "+ name +" "+ id + " "+ salary);
    }
    void increaseSalary(double percentage){
        if(percentage < 0){
            return;
        }
        percentage /= 100;
        this.salary += percentage*this.salary;
    }

    public double getSalary(){
        return salary;
    }
    
    public void setSalary(double salary){
        if(salary > 0){
            this.salary = salary;
        }else{
            System.out.println("Invalid Salary");
        }
    }

    public static void main(String[] args) {
        Employee e1 = new Employee("jay",1,40000);
        Employee e2 = new Employee("aman",2,50000);

        e1.displayDetails();
        e2.displayDetails();

        e1.increaseSalary(10);

        e1.displayDetails();
        e2.displayDetails();

        e1.setSalary(60000);
        System.out.println(e1.getSalary());
        e1.setSalary(-10000);
        System.out.println(e1.getSalary());
    }
}