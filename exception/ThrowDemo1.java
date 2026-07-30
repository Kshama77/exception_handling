package exception;

import java.util.Scanner;

public class ThrowDemo1 {
    public static void main(String[] args) {
        System.out.println("Enter a valid and allowed user==");
        Scanner input = new Scanner(System.in) ;
       String enteredName = input.nextLine() ;
       try
       {
           if(enteredName.equals("donald"))
           {
               Exception exception = new Exception("donald is permitted") ;
               throw exception ;
           }
       }catch(Exception e)
       {
           System.out.println(e.getMessage());
           return ;
       }
        System.out.println("Welcome" +enteredName);
        System.out.println(("Thank You"));

    }
}
