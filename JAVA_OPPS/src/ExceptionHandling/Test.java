package ExceptionHandling;

public class Test {
    public static void main(String[] args) {
        try {
            int a = 10;
            int b = 4;
            int result = a / b;   // Exception occurs here
            System.out.println(result);
        } 
        catch (Exception e) {
            System.out.println("Cannot divide by zero");
        }
    }
}