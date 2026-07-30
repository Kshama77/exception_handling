package exception;

//ArithmeticException ex = new ArithmeticException() ;
//Exception ex = new ArithmeticException() ;// better if we do not know what kind of exception will come

public class ExceptionDemo3 {
    public static void main(String[] args) {
        try {
        int a = 100;
        int b = 0;
        int result = a / b;//ArithmeticException is occured
            System.out.println("result is " + result);
        }
        catch (ArithmeticException e)
        {
            System.out.println("exception came and is handled");
        }
        System.out.println("End of program");
    }
}


