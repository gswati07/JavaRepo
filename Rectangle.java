/*Create a class Rectangle with attributes length and width, each defaulting to 1.
The class should include set and get methods for both attributes,
and a method to calculate the area of the rectangle.*/

public class Rectangle {
    private double length, width;

    public Rectangle() {
        this.length = 1;
        this.width = 1;
    }

    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }

    public void setLength(double length) {
        if (length > 0) {
            this.length = length;
        } else {
            System.out.println("length must be positive");
        } }
    public void setWidth(double width) {
        if (width > 0) {
            this.width = width;
        } else {
            System.out.println("width must be positive");
        }}

    public double calculateArea() {
        return length * width;
    }
    public static void main(String[] args){
        Rectangle R1 = new Rectangle();
        System.out.println("Default Area: " + R1.calculateArea());

        R1.setLength(5.23);
        R1.setWidth(4.2);
        System.out.println("Updated Area: " + R1.calculateArea());
    }



        }
