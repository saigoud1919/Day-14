package com.codegnan.arrays;

public class FirstLast6 {
	public static boolean FirstLast6(int[] arr) {
		boolean proceed=false;
		for(int i=0;i<arr.length;i++) {
			if(i==0&&arr[i]==6) {
				proceed=true;
			}
			if(i==arr.length-1&&arr[i]==6) {
				proceed=true;
			}
		}
			return proceed;
	}

	public static void main(String[] args) {
		int[] arr1= {6,1,2,3};
		int[] arr2= {1,2,6};
		int[] arr3= {3,6,1};
		int[] arr4= {6};
		
		System.out.println(FirstLast6(arr1));
		System.out.println(FirstLast6(arr2));
		System.out.println(FirstLast6(arr3));
		System.out.println(FirstLast6(arr4));
	}
}	