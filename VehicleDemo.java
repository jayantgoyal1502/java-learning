class Vehicle{
    String brand;
    int speed;

    Vehicle(String brand, int speed){
        this.brand = brand;
        this.speed = speed;
    }

    void displayInfo(){
        System.out.println("Brand : "+brand);
        System.out.println("Speed : "+speed);
    }
}

class Car extends Vehicle{
    int numberOfDoors;
    Car(String brand, int speed, int numberOfDoors){
        super(brand,speed);
        this.numberOfDoors = numberOfDoors;
    }
    void displayCarDetails(){
        displayInfo();
        System.out.println("Doors : "+ numberOfDoors);
    }
}

public class VehicleDemo{
    public static void main(String[] args){
        Car c = new Car("Toyota", 120, 4);
        c.displayCarDetails();
    }
}