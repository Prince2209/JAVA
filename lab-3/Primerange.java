import java.util.Scanner;
public class Primerange {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);

        System.out.println("Enter the starting value of range: ");
        int start = sc.nextInt();

        System.out.println("Enter the Ending value of range: ");
        int end = sc.nextInt();

        System.out.println("Prime numbers in the range " + start + " to " + end + " are:");

        if (start>end) {
            int temp = start;
            start = end;
            end = temp;
        }
        if (start>end) {
            for (int i = end; i >start; i--) {
            if (isPrimeno(i)) {
                System.out.println(i);
            }
        }
        }

        else{
           for (int i = start; i < end; i++) {
                if (isPrimeno(i)) {
                System.out.println(i);            }
        }
        sc.close();
    }
        }


    public static boolean isPrimeno(int n) {
        if (n <= 1) {
            return false; 
        }
        for (int j = 2; j <= (n/2); j++) {
            if (n % j == 0) {
                return false;
            }
        }
        return true; 
    }
}