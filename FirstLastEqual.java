package com.codegnan.arrays;

public class FirstLastEqual {
	public static boolean checkFirstLast(int[] arr) {
		if(arr.length>=1) {
			if(arr[0]==arr[arr.length-1]) {
				return true;
			}
		}
		return false;
	}
	public static void main(String[] args) {
		int[] arr1= {1,2,3,1};
		int[] arr2= {7,2,7};
		int[] arr3= {5};
		int[] arr4= {1,2,3};
		System.out.println(checkFirstLast(arr1));
		System.out.println(checkFirstLast(arr2));
		System.out.println(checkFirstLast(arr3));
		System.out.println(checkFirstLast(arr4));
	}

}
