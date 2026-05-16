import java.util.Scanner;

public class Prime{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);

		System.out.println("Enter no. :");
		int a=sc.nextInt();

		int counter=0;

		for(int i=1;i<=a;i++){
			if(a%i == 0){
				counter+=1;
			}
		}
		if(counter == 2){
			System.out.println("Prime");
		}
		else{
			System.out.println("Not Prime");
		}
	}
}