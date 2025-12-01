// Create a class MessagePrinter with a method printMessage(String name) which prints the message "hello <name>".
public class MessagePrinter {
    public void printMessage(String name){
        System.out.println("Hello " + name );

    }
    public static void main(String[] args){
        MessagePrinter mp=new MessagePrinter();
        mp.printMessage("swastika");
    }
}
