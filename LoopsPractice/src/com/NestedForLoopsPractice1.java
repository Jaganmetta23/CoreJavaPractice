package com;
import java.util.Scanner;
public class NestedForLoopsPractice1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter any number");
		int num=sc.nextInt();
		
/*---Print Multiplication Tables from 1 to N Using Nested for Loops
		for(int i=1;i<=num;i++)
		{
			System.out.println("Table of:"+i);
			
			for(int j=1;j<=10;j++)
			{
				System.out.println(i+"X"+j+"="+(i*j));
			}
		}
		
	*/
		//Print a Square Star Pattern Using Nested for Loops
		
		for(int i=0;i<=num;i++)
		{
			System.out.println("*");
			for(int j=1;j<num;j++)
			{
				System.out.print("*");
			}
		}
			
   }
}
