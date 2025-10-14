package basic_Programs;

import java.util.Scanner;

public class Factorial {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter  any number that you want to find factorial ");
		
		
		int N =scanner.nextInt();
		int result = 1;
		for(int i=1;i<=N;i++) {
			result *=i;
			
		}
		
		System.out.println("Factorial of :"+N);
		System.out.println(" is "+result);
		
		scanner.close();
	}


}
