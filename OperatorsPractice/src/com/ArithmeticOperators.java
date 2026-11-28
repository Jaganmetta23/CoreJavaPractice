package com;

public class ArithmeticOperators {

	int age1=50;
	int age2=15;
	int sum=age1%age2;
	

	float temp1= 2.3f;
	float temp2= 9.9f;
	float sumtemp=temp1%temp2;
	
	String str1="jagan ";
	String str2="metta";
	String sumstr=str1+str2;
	
	public static void main(String[] args) {
		ArithmeticOperators obj=new ArithmeticOperators();
		
		System.out.println(obj.sum);
		System.out.println(obj.sumtemp);
		System.out.println(obj.sumstr);
	}
   
	
	
}
