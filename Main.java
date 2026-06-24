public class Main {
    public static void main(String[] args) {
        Customer customer = new Customer("Alice");
        customer.setTpNo(5551234);
        customer.setAddress("123 Main St");

        Item item = new Item(101, "Laptop");
        item.setPrice(999.99);

        customer.buyItem(101);
        System.out.println();

        // 2. Test Manager
        Manager manager = new Manager("Bob");
        manager.setAge(40);
        manager.setSalary(85000.00);
        manager.setAddress("456 Oak Ave");
        manager.setBranchName("Downtown Operations");

        manager.printDetails();
        System.out.println("Branch : " + manager.getBranchName());
        System.out.println();

        // 3. Test Cashier
        Cashier cashier = new Cashier("Charlie");
        cashier.setAge(25);
        cashier.setSalary(45000.00);
        cashier.setAddress("789 Pine Rd");
        cashier.setWorkHours(40.5);

        cashier.printDetails();
        System.out.println("Hours  : " + cashier.getWorkHours());
    }
}


abstract class Person {
    private String name;
    private String address;

    public Person(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getAddress(){
        return address;
    }
    public void setAddress(String address){
        this.address = address;
    }

}

class Employee extends Person {
    private int age;
    private double salary;

    public Employee(String name){
        super(name);
    }
    public int getAge(){
        return age;
    }
    public void setAge(int age){
        this.age = age;
    }
    public double getSalary(){
        return salary;
    }
    public void setSalary(double salary){
        this.salary = salary;
    }
    public void printDetails(){
        System.out.println("Employee Details");
        System.out.println("Name: " + getName());
        System.out.println("Address: " + getAddress());
        System.out.println("Age: " + getAge());
        System.out.println("Salary: " + getSalary());
    }

}

class Manager extends Employee {
    private String branchName;
    public Manager(String name){
        super(name);
    }
    public String getBranchName(){
        return branchName;
    }
    public void setBranchName(String branchName){
        this.branchName = branchName;
    }
}

class Cashier extends Employee {
    private double workHours;
    public Cashier(String name){
        super(name);
    }
    public double getWorkHours(){
        return workHours;
    }
    public void setWorkHours(double workHours){
        this.workHours = workHours;
    }
}


class Customer extends Employee {
    private int tp_no;

    public Customer(String name){
        super(name);
    }
    public int getTpNo(){
        return tp_no;
    }
    public void setTpNo(int tp_no){
        this.tp_no = tp_no;
    }
    public void buyItem(int item_id){
        System.out.println("Customer " + getName() + "buy item id" + item_id);
    }
}

class Item {
    private int item_code;
    private String item_name;
    private double price;

    public Item(int item_code, String item_name){
        this.item_code = item_code;
        this.item_name = item_name;
    }

    public void setPrice(double price){
        this.price = price;
    }
}




