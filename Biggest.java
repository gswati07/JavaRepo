/*Create a class Biggest that contains a
single-dimensional array as a data member and a
method display() to find and display the largest element of the array.*/
public class Biggest {
    private int[] arr;

    public Biggest(int[] arr) {
        this.arr = arr;
    }

    public void display() {
        if (arr.length == 0 || arr == null) {
            System.out.println("Array is empty");
            return;
        }
        int num = arr[0];
        for (int i : arr) {
            if (i > num) {
                num = i;
            }
        }
        System.out.println("The largest element in the array is: " + num);

    }

    public static void main(String[] args) {
        int[] arr1 = {12, 25, 53, 96, 4, 0};
        Biggest B1 = new Biggest(arr1);
        B1.display();
        int[] arr2 = {-5, -2, -10, -1};
        Biggest B2 = new Biggest(arr2);
        B2.display();
    }
}
