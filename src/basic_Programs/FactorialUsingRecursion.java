	
package basic_Programs;

import java.util.Scanner;

public class FactorialUsingRecursion {

	//recursion to calculate factorial
	public static int  factorial(int n) {
		if(n == 1)
			return 1;
		return n*factorial(n-1);				
	}
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter any number to find the factorial");
		
		int N =scanner.nextInt();
		
		int result =factorial(N);
		
		System.out.println("Factorial of "+N+" is ");	
		System.out.println(result);
			
		scanner.close();
		
	}
}
