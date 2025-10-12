package basic_Programs;

import java.util.Scanner;
import java.util.TreeSet;


public class Divisor {
	public static void main(String[] args) {
		/*
		 * This program finds all the divisor of the given no N
		 */
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the value of the number :");
		int N = scanner.nextInt();
		
		
		TreeSet<Integer> divisors = new TreeSet<Integer>();
		for(int i=1; i<N ; i++) {
			int d = N  % i ;
			if(d==0) {
				divisors.add(i);
				divisors.add(N/i);
			}
			if(N/i <= i)
				break;
		}
		
		System.out.println("The divisors of "+N+" are :"+divisors.toString());
		System.out.println("Numbers of the Divisors are :"+divisors.size());
		scanner.close();
		
		
		
	}
	
	
}
