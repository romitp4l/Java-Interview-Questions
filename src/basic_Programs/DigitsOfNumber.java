package basic_Programs;

import java.util.ArrayList;
import java.util.Scanner;

public class DigitsOfNumber {
	public static void main(String[] args) {
		// finding the digits of the number without using the string function 
		
		Scanner scanner = new  Scanner(System.in);
		System.out.println("Enter any positive integer ::");
		int num = scanner.nextInt();
		
		ArrayList<Integer> digitList = new ArrayList<Integer>();
		while(num > 0) {
			int unitDigit = num % 10 ;
			digitList.add(0,unitDigit);
			num /= 10;
	
		}
		
		System.out.println(" The digits of given number is :");
		
		for(int digit : digitList) {
			System.out.println(digit+" ");
		}
	}
}
