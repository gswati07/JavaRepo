//  Create a class Employee with overloaded constructors to initialize employee details based on different combinations of arguments. Ensure the constructors support the creation of objects in various ways.
public class Employee {
    private String name;
    private String dept;
    private int id ;
    public Employee(String name){
        this.name =name;
    }
    public Employee(String name, int id){
        this.name=name;
        this.id=id;
    }
    public Employee(String name, int id, String dept){
        this.name=name;
        this.id=id;
        this.dept=dept;

    }
    public void displayDetails() {
        System.out.println("Employee name :" + name);
        if (id != 0) {
            System.out.println("Employee id :" + id);
        }
        if (dept != null) {
            System.out.println("Employee dept :" + dept);
        }
    }



    public static void main(String[] args)
    {
        Employee emp1=new Employee("shivam");
        emp1.displayDetails();
        Employee emp2=new Employee("Sakhi", 231);
        emp2.displayDetails();
        Employee emp3=new Employee("sriya", 232, "Validation");
        emp3.displayDetails();
    }}
