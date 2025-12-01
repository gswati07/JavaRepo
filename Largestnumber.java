/* Write a program to accept three numbers and find the largest of the three using method overloading.*/
public class Largestnumber{
    public int findLargest(int num1, int num2,int num3){
        int large=num1;
        if (num1 < num2){
            large=num2;
        }
        if (large < num3){
            large = num3;
        }
        return large;
    }

    public double findLargest(double num1, double num2, double num3){
        double large=num1;
        if (num1 < num2){
            large=num2;
        }
        if (large < num3){
            large = num3;
        }
        return large;
    }
    public static void main(String[] args){
        Largestnumber L1=new Largestnumber();
        double largest = L1.findLargest(55.36, 22.3, 55.37);
        System.out.println("the largest number is : " + largest);

        Largestnumber L2=new Largestnumber();
        int Largest= L1.findLargest(2,6,5);
        System.out.println("The largest number is : " + Largest);
    }
}
