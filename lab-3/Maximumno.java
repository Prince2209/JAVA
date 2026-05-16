import java.util.Scanner;

public class Maximumno{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);

		System.out.println("Enter no-1: ");
		int a=sc.nextInt();

		System.out.println("Enter no-2: ");
		int b=sc.nextInt();

		System.out.println("Enter no-3: ");
		int c=sc.nextInt();

		int max=(a>b)?((a>c)?(a):b):((b>c)?(b):(c));

		System.out.println("Max no. is: "+max);
	}
}