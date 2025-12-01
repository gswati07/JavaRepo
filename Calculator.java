//Create a class Calculator with the following methods:calculateSum(int number1, int number2) to calculate the sum of two numbers.
//calculateDifference(int number1, int number2) to calculate the difference between two numbers.
public class Calculator {
    public void calculateSum(int num1, int num2){
        int sum = num1 + num2;
        System.out.println("The sum is :" + sum);
    }
    public void calculateDiff(int num1,int num2){
        int diff= num1 - num2;
        System.out.println("the difference is : " + diff);
    }
    public static void main(String[] args){
        Calculator cl=new Calculator();
        cl.calculateSum(23,79);
        cl.calculateDiff(12,5);
    }
}
