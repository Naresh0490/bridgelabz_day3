package com.bridge;

import java.util.Scanner;

public class Program4 {

	public static void main(String[] args) 
	{
		Scanner scanner = new Scanner(System.in);
		int N=scanner.nextInt();
		int [] arr = new int[N];
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=scanner.nextInt();
		}
		int res = smallestElement(arr);
		System.out.println(res);
	}
	public static int smallestElement(int []arr)
	{
		int smallest=Integer.MAX_VALUE;
		for(int x:arr)
		{
			if(x<smallest)
			{
				smallest=x;
			}
		}
		return smallest;
	}

}
