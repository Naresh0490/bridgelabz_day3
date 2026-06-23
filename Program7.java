package com.bridge;

import java.util.Scanner;

public class Program7 {

	public static void main(String[] args)
	{
		Scanner scanner = new Scanner(System.in);
		int N=scanner.nextInt();
		int [] arr = new int[N];
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=scanner.nextInt();
		}
		oddPosition(arr);
	}
	public static void oddPosition(int [] arr)
	{
		for(int i=0;i<arr.length;i++)
		{
			if(i%2!=0)
			{
				System.out.print(arr[i]+" ");
			}
		}
	}

}
