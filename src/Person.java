public class Person {
    private String name;
    private int age;
    private String city;
    // this is called Constructor Chaining 
    // this is useful when we want to create multiple objects with same initial values by using this or super and it take from the person class.
    // Constructor with name only
    public Person(String name) {
        this(name, 0, "Unknown"); // Calls the full constructor
    }

    // Full constructor
    public Person(String name, int age, String city) {
        this.name = name;
        this.age = age;
        this.city = city;
    }
    public Person(String name,int age){
        this(name , age , "Unknown");
    }
    public Person(){
        this("Unknown_Person", 0, "Unknown");
    }
    public void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age + ", City: " + city);
    }

    public static void main(String[] args) {
        Person person1 = new Person("Mike");
        Person person2 = new Person("Sarah", 25, "New York");
        Person person3 = new Person("Lyhour",14);
        Person person4 = new Person();
        person1.displayInfo();
        person2.displayInfo();
        person3.displayInfo();
        person4.displayInfo();
    }
}