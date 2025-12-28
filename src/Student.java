public class Student {
    String name;
    int age;

    // Constructor
    public Student(String studentName, int studentAge) {
        name = studentName;
        age = studentAge;
    }
    public Student(){
        name = "Unknown";
        age = 0;
    }
    
    public void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    public static void main(String[] args) {
        // Create objects using constructor
       
        Student student3 = new Student();
        
        student3.display();
    }
}