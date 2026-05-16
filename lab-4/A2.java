import java.util.Scanner;

public class A2{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of an array :");
		int n=sc.nextInt();

		int[] arr=new int [n];
		int sum=0;

		for (int i=0;i<n;i++){
			System.out.println("Enter no :"+(i+1));
			arr[i]=sc.nextInt();
			sum=sum+arr[i];
		}
		double x=sum/5;
		System.out.println("Your average is :"+x);
	}
}