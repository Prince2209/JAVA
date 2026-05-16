import java.util.Scanner;

public class Palindrome{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);

		System.out.println("Enter no.: ");
		int a=sc.nextInt();

		int temp=a,rem,rev=0;

		while(a != 0){
			rem = a%10;
			rev=rem+(rev*10);
			a/=10; 
		}
		if(rev == temp){
			System.out.println("Palindrome");
		}
		else{
			System.out.println("Not Palindrome");
		}
	}
}