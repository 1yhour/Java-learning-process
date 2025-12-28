import java.util.*;

class DivByZeroException extends Exception {

    DivByZeroException(){
        super("Can't divide by zero.");
    }
    DivByZeroException(String st){
        super(st);
    }
    public String toString(){
        return "Error! Cannot divide by zero.!";
    }
}
class DivByZero {
    public static void main(String args[]){
        double x, y, result=0;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter x value : ");
        x = sc.nextDouble();
        System.out.print("Enter y value : ");
        y = sc.nextDouble();
        try {
            if (y == 0)
                throw new DivByZeroException();
            result = x / y;
        } catch(DivByZeroException exc){
            exc.printStackTrace();
            System.out.println(exc.getMessage());
            System.out.println("Error! Can't div by zero.");
        }
        System.out.println("Result = " + result);
    }
    
}
