class Employee{
    String name;
    int id;
    
    void displayDetails(){
        System.out.println(name + 
        " " + id);
    }
}

class Developer extends Employee{
    String programmingLanguage;
    void writeCode(){
        System.out.println(name + " writes "+ programmingLanguage + " code");
    }
}


public class InheritanceDemo{
    public static void main(String[] args){
        Developer d = new Developer();
        d.name = "Rahul";
        d.id = 101;
        d.programmingLanguage = "Java";

        d.displayDetails();
        d.writeCode();
        
    }
}