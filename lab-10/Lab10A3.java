// Write a java program to create Custom Exception ( DarshanUniException). 
// Catch this exception using throw clause and print appropriate message.
import java.util.Scanner;
class LabException extends Exception{
    LabException(String str){
        super(str);
    }
} 
public class Lab10A3{
    public static void main(String[] args){
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter Darshan University*: ");
       String str = sc.nextLine();
        try{
            if(str.equals("DarshanUniversity")){
                System.out.println("Correct");
            }
            else{
                throw new LabException("Incorrect");
            }
        }
        catch(Exception e){
           e.printStackTrace();
        }
    }
}