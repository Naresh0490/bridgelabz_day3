package com.bridge;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Program2 {

	public static void main(String[] args) 
	{
		Scanner scanner = new Scanner(System.in);
		int N=scanner.nextInt();
		int [] arr = new int[N];
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=scanner.nextInt();
		}
		frequencyOfElements(arr);
	}
	public static void frequencyOfElements(int []arr)
	{
		LinkedHashMap<Integer,Integer> map = new LinkedHashMap<>();
		for(int i=0;i<arr.length;i++)
		{
			map.put(arr[i],map.getOrDefault(arr[i],0)+1);
		}
		for(Map.Entry<Integer, Integer> entry:map.entrySet())
		{
			System.out.print(entry.getKey()+"-"+entry.getValue()+" ");
		}
	}

}
