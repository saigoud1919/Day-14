package com.codegnan.arrays;

public class SumAsgn {

	public static void main(String[] args) {
		int[] arr1= {1,2,3};
		int[] arr2= {5,5};
		int[] arr3= {8,2,1,4};
		int[] arr4= {};
		
		System.out.println(SumAsgn(arr1));
		System.out.println(SumAsgn(arr2));
		System.out.println(SumAsgn(arr3));
		System.out.println(SumAsgn(arr4));
	}
	public static int SumAsgn(int[] arr) {
		int sum=0;
		for (int i=0;i<arr.length;i++) {
			if(i<2) {
				sum=sum+arr[i];
			}
		}
		return sum;
	}

}
