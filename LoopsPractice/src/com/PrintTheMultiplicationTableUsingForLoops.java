package com;
import java.util.Scanner;

public class PrintTheMultiplicationTableUsingForLoops {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter table number");
		int num=sc.nextInt();
		System.out.println("Enter number of times");
		int times=sc.nextInt();
	 for(int i=1;i<=times;i++) 
	 {
		 System.out.println(num+"x"+i+"="+(num*i));
		 
	 }
	 sc.close();
		
	}
	

}
