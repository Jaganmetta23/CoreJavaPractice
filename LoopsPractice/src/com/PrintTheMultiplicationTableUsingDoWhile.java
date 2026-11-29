package com;

import java.util.Scanner;

public class PrintTheMultiplicationTableUsingDoWhile {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter table number");
		int num=sc.nextInt();
		System.out.println("Enter number of times");
		int times=sc.nextInt();
		int i=1;
		do {
			System.out.println(num+ "X" +i+"="+(num*i));
		i++;
		}
		while(i<=times);
	}
}
