class Rectangle_Calculate{
    private double width;
    private double length;
        public Rectangle_Calculate(){
            this.length = 1;
            this.width = 1; // Default width is 1 if not specified in constructor
        }
        public Rectangle_Calculate(double length){
            this.length = length;
            this.width = length; // Default width is 1 if not specified in constructor
        }
        public Rectangle_Calculate(double length, double width){
            this(length);
            this.width = width;
            
        }

        double Calculate(){
            return length * width;
        }
        void display(){
            System.out.println("Length: "+length + " Width: "+width);
            System.out.println("Area: "+ Calculate());
        
    }
}
    public class Rectangle{
        public static void main(String[] args) {
            Rectangle_Calculate rect = new Rectangle_Calculate();
            Rectangle_Calculate rect2 = new Rectangle_Calculate(5);
            Rectangle_Calculate rect3 = new Rectangle_Calculate(5, 3);
            rect.display();
            rect2.display();
            rect3.display();
    } 
}