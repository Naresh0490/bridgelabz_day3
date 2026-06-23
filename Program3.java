package com.bridge;

import java.util.Scanner;

public class Program3 {

	public static void main(String[] args) 
	{
		Scanner scanner = new Scanner(System.in);
		int N=scanner.nextInt();
		int [] arr = new int[N];
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=scanner.nextInt();
		}
		int res = largestElement(arr);
		System.out.println(res);
	}
	public static int largestElement(int []arr)
	{
		int first=Integer.MIN_VALUE;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]>first)
			{
				first=arr[i];
			}
		}
		return first;
	}

}
