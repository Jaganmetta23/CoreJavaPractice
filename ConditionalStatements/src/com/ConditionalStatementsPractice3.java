package com;
import java.util.Scanner;

public class ConditionalStatementsPractice3 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
/*---Even or Odd Menu
		System.out.println("Please select 1 or 2");
		int num=sc.nextInt();
		switch(num) {
		case 1:
			System.out.println("Even number");
			break;
		case 2:
			System.out.println("Odd number");
			break;
		default:
			System.out.println("Invalid choice");
*/


		System.out.println("please enter the First number");
		int num1=sc.nextInt();
		System.out.println("please enter the Second number");
	     int num2=sc.nextInt();
		System.out.println("please select the operations:+,-,*,/");
		char ch=sc.next().charAt(0);
		switch(ch) 
		{
		case '+':
			System.out.println(num1+num2);
		    break;
		case '-':
			System.out.println(num1-num2);
			break;
		case '*':
			System.out.println(num1*num2);
		   break;
		case '/':
			System.out.println(num1/num2);
			break;
		default:
			System.out.println("Invalid operator");
	
		}
	}

}
