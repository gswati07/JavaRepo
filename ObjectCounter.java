//Create a program that keeps track of the number of objects created and displays the count in a function

public class ObjectCounter {
    private static int count=0;
    public ObjectCounter(){
        count++;

    }
    public void countobject(){
        System.out.println(count);
    }
    public static void main(String[] args){
        ObjectCounter obj1=new ObjectCounter();
        ObjectCounter obj2=new ObjectCounter();
        ObjectCounter obj3=new ObjectCounter();
        obj3.countobject();

    }
}
