package exception;

public class ExceptionDemo2 {
    public static void main(String[] args) {
        int a = 100;
        int b = 10;
        try {
            int result = a / b;//ArithmeticException is occured
            System.out.println("result is " + result);
            System.out.println("End of program");
        }
        catch (Exception e)
        {
            System.out.println("exception is handled");
        }
        System.out.println("End of program");
    }
}