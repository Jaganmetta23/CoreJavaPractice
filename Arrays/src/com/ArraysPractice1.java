package com;

public class ArraysPractice1 {
	public static void main(String[] args) {
/*--Print Array Elements
		int arr[]= {10,20,30,40,50};
		for(int i=0;i<arr.length;i++)
		{
			System.out.println(arr[i]);
		}
*/ 
/*----Find the Sum of Array Elements
 * 	int arr[]= {10,20,30,40,50};
		int sum=0;
		for(int i=0;i<arr.length;i++)
			sum=sum+arr[i];
		{
			System.out.println(sum);
			
		}	
 * 
 */
/*--Find the Largest Element
 *  int arr[]= {50,30,180,90,60,100};
	int largest=arr[0];
	for(int i=0;i<arr.length;i++)
	{
		if(arr[i]>largest)
		{
			largest=arr[i];
		}
	}
	System.out.println(largest);
 */
		
/*-----Find Even Numbers	
	int numbers[]= {1,2,3,4,5};
	for(int i=0;i<numbers.length;i++)
	{
		if(numbers[i]%2==0)
		{
			System.out.println(numbers[i]);
		}
	}
*/	
	int nums[]= {2,4,6,8,10,1,3,5};
	int evencount=0;
	int oddcount=0;
	for(int i=0;i<nums.length;i++)
		
	{
		if(nums[i]%2==0) 
		{
			evencount=evencount++;
			System.out.println("even count"+evencount);
		}
		else
		{
			oddcount=oddcount++;
			System.out.println("odd count"+oddcount);
		}
		
	}
	
  }
}
