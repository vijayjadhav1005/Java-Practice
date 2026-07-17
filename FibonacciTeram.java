package Quetion;

import java.util.Scanner;

public class FibonacciTeram {

	public static void main(String[] args) {
		
		
		Scanner sc  = new Scanner(System.in);
		System.out.println("Enter number :");
		int number = sc.nextInt();
		
		
		int num  = 0;
		int num1 = 1;
		int num2;
		
		
		for (int i = 1; i <=number; i++) {
			
			System.out.println(num);
			num2 = num + num1;
			num = num1;
			num1 = num2;	
		}
	}
	
}
