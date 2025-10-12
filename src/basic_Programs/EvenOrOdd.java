	
package basic_Programs;

import java.util.Scanner;

public class EvenOrOdd {

	public static void main(String[] args) {
//		System.out.println(" This is just testing the program ");
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter any number :  ");
		
		int num = scanner.nextInt();
		if(num % 2 == 0) {
			System.out.println("Given number is EVEN");		
		}else {
			System.out.println("Given number is ODD");
		}
		
		scanner.close();
		
	}
}
