package com;
import java.util.Scanner;

public class ArraysPractice2 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
/*--Reverse an array
		System.out.println("enter the values");
		int arr[]=new int[5];
	for(int i=0;i<arr.length;i++) {
		arr[i]=sc.nextInt();
	}
	System.out.println("reversed array: ");
	for(int i=arr.length-1;i>=0;i--)
	{
		
		System.out.println(arr[i]);
	}
	
*/
/*--	avg of the elements in array	
	System.out.println("Please enter the numbers");	
		int arr[]=new int[5];
		int sum=0;
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
			sum=sum+arr[i];	
		}
		double avg=(double)sum/arr.length;
	System.out.println("Average is: "+avg);
*/
		System.out.println("Please enter the numbers");

		int arr[] = new int[5];

		for (int i = 0; i < arr.length; i++) {
		    arr[i] = sc.nextInt();
		}

		for (int i = 0; i < arr.length; i++) {
		    for (int j = i + 1; j < arr.length; j++) {
		        if (arr[i] == arr[j]) {
		            System.out.println("duplicate: "+arr[i]);
		        }
		    }
		}
	
	
	    }
	}



