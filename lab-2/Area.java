import java.util.Scanner;

public class Area{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);

		System.out.println("enter side-1 :");
		double a = sc.nextDouble();

		System.out.println("enter side-2 :");
		double b = sc.nextDouble();

		System.out.println("Area is= "+(a*b));

	}
}