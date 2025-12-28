public class ThrowExample {
    static void checkAge(int age) {
        if (age < 18) {
            throw new IllegalArgumentException("You must be 18+ to vote.");
        } else {
            System.out.println("You can vote.");
        }
    }

    public static void main(String[] args) {
        checkAge(19);
    }
}
