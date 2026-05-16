import java.util.Scanner;

public class A1{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);

		System.out.println("Enter sentence: ");
		String str=sc.nextLine();

		char ch;
		int a=0,b=0;

		for(int i=0;i<=str.length()-1;i++){
			ch=str.charAt(i);
			if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
			   ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U'){
				a++;
			}
			else{
				b++;
			}
		}
		System.out.println(a);
		System.out.println(b);
	}
}