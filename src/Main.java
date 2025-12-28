class testing{
    class Present{
        String name;
        int age;
        String departement;
        Present(String name, int age){
            this.age = age;
            this.name = name;
        }
        Present(String name, int age,String department){
            this(name, age);
            this.departement = department;
        }
        void display(){
            System.out.println("Name"+name);
            System.out.println("Age"+age);
            System.out.println("Department"+departement);

        }
    class Children extends Present  {
        Children(String name, int age){
            super(name,age);
        }
    }
}
}
public class Main{
    public static void main(String[] args) {
        Child present = new Present("Lyhour",20);
        present.display();
    }
}
