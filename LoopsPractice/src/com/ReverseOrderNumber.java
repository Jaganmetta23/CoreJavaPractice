package com;
import java.util.Scanner;

public class ReverseOrderNumber {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the number");
	int rev=sc.nextInt();
	System.out.println("your reversed order was:");
	for(int i=rev;i>=1;i--)
	{
		System.out.println(i);
	}
 }
}
