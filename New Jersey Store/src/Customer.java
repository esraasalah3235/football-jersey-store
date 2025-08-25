/**
 * this is the class about consumer information
 */
public class Customer {
    private String name;
    private int age;

    public Customer(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void displayCustomer() {
        System.out.println("Customer: " + name + " | Age: " + age);
    }
}
