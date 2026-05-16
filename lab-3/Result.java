import java.util.Scanner;

public class Result{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter mark in first subject: ");
        int marks1 = sc.nextInt();

        System.out.print("Enter mark in second subject: ");
        int marks2 = sc.nextInt();

        System.out.print("Enter mark in third subjects: ");
        int marks3 = sc.nextInt();

        System.out.print("Enter mark in fourth subjects: ");
        int marks4 = sc.nextInt();

        System.out.print("Enter mark in fifth subjects: ");
        int marks5 = sc.nextInt();

        int percentage = ((marks1+marks2+marks3+marks4+marks5)/5);

        if (percentage>=60) {
            System.out.println("First Division");
        }

        else if (percentage>=50 && percentage<=59) {
            System.out.println("Second Division");
        }

        else if (percentage>=40 && percentage<=49) {
            System.out.println("Third Division");
        }

        else if (percentage<40) {
            System.out.println("fail");
        }

        sc.close();
        

    }
}