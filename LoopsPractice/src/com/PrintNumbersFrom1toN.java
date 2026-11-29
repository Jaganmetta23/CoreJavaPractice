package com;
import java.util.Scanner;

public class PrintNumbersFrom1toN {
	
 public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Please enter a number:");
	int num=sc.nextInt();
	System.out.println("Your numbers are:");
	
      
/*--using for loop:
 
 	for(int i=1;i<=num;i++)
	{ 
		
		System.out.println(i);
	}
	sc.close();
*/
	
  /* --using while loop:
   
	int i=1;
	while(i<=num) {
		System.out.println(i);
		i++;	
	}
	*/
	
	int i=1;
	do {
		System.out.println(i);
		i++;
	}
	while(i<=num);
	
	
	
	
}
}
