package Quetion;

import java.util.Scanner;

public class FibonacciMaxValue {

	
	public static void main(String[] args) {
		
			Scanner sc  = new Scanner(System.in);
			System.out.println("Enter Numebr");
			int number = sc.nextInt();
			
			int num = 0;
			int num1 = 1;
			int num2;
			
			while(num < number)
			{
				System.out.println(num);
				num2 = num + num1;
				num = num1;
				num1 = num2;
				
			}
			
		}
		
		

			
		}
		
		
		
		
		
		
		
	

