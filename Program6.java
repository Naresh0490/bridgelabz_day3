package com.bridge;

import java.util.Scanner;

public class Program6 {

	public static void main(String[] args) 
	{
		Scanner scanner = new Scanner(System.in);
		int N =scanner.nextInt();
		int [] arr = new int[N];
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=scanner.nextInt();
		}
		reverseArray(arr);
	}
	public static void reverseArray(int [] arr)
	{
		for(int i=arr.length-1;i>=0;i--)
		{
			System.out.print(arr[i]+" ");
		}
	}

}
