package com.bridge;

import java.util.Scanner;

public class Program1 {

	public static void main(String[] args) 
	{
		Scanner scanner = new Scanner(System.in);
		int N=scanner.nextInt();
		int [] arr = new int[N];
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=scanner.nextInt();
		}
		printArrayElements(arr);
	}
	public static void printArrayElements(int []arr)
	{
		boolean found=false;
		for(int i=0;i<arr.length;i++)
		{
			if(found)
			{
				System.out.print(",");
			}
			System.out.print(arr[i]);
			found=true;
		}
	}

}
