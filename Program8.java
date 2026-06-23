package com.bridge;

import java.util.Scanner;

public class Program8 {

	public static void main(String[] args) 
	{
		Scanner scanner = new Scanner(System.in);
		int N =scanner.nextInt();
		int [] arr = new int[N];
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=scanner.nextInt();
		}
		removeDuplicates(arr);
	}
	public static void removeDuplicates(int []arr)
	{
		int [] res=new int[arr.length];
		int k=0;
		for(int i=0;i<arr.length;i++)
		{
			boolean isDuplicate=false;
			for(int j=0;j<k;j++)
			{
				if(arr[i]==res[j])
				{
					isDuplicate=true;
				}
			}
			if(!isDuplicate)
			{
				res[k++]=arr[i];
			}
		}
		for(int i=0;i<k;i++)
		{
			System.out.print(res[i]+" ");
		}
	}

}
