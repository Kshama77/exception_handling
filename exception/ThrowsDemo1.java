package exception;

import java.util.Scanner;

public class ThrowsDemo1 {
    static String takeInput() throws Exception
        {
            System.out.println("enter a valid and allowed user ==");
            Scanner input = new Scanner(System.in) ;
            String enteredName = input.nextLine();
            if (enteredName.equals("donald"))
            {
                Exception exception = new Exception("donald not permitted") ;
                throw exception ;
            }
            return enteredName ;
        }
    public static void main(String[] args) {
        String enteredName ;
        try
        {
            enteredName = takeInput() ;
        }catch (Exception e)
        {
            System.out.println(e.getMessage());
            return ;
        }
        System.out.println("Welcome" +enteredName);
        System.out.println("Thank You");
    }
}
