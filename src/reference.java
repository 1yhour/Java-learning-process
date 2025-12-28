import java.util.Scanner;
class  input{
    public String name;
    public int age;
    public char gender;
    input(){}
    input(String name, int age, char gender){
        this.name = name;
        this.age = age;
        this.gender = gender;
    }
    public void Userinput(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Name:");
        name = scanner.nextLine();
        System.out.println("Enter Age:");
        age = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Enter Gender (M/F):");
        gender = scanner.next().charAt(0);
    }
    public void displayUser(){
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
        System.out.println("Gender: "+gender);
    }
}
public class reference {
    public static void main(String[] args) {
        input user1= new input();
        user1.Userinput();
        input user2 = user1;
        user1.displayUser();
    }
}
