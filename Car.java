/*  Create a class Car with attributes make, model, and year.
The class should have a method displayDetails() that prints the details of the car.
Include a constructor to initialize these attributes.
Create an instance of the Car class and display its details.*/
public class Car {
    private String make;
    private String model;
    private int year;

    public void displayDetails(){
        System.out.println("car : " + make);
        System.out.println("model : " + model);
        System.out.println("year : " + year);

    }
    public Car(String make,String model, int year){
        this.make=make;
        this.model=model;
        this.year=year;

    }
    public static void main(String[] args){
        Car c1=new Car("Toyota", "Corolla", 2025);
        c1.displayDetails();
        Car c2=new Car("Hyndai", "genesis", 2022);
        c2.displayDetails();
    }

}
