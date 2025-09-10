package com.codegnan.arrays;

public class CommonEnd {
	public static boolean commonEnd(int[] a,int[] b) {
		if(a[0]==b[0]||a[a.length-1]==b[b.length-1]) {
			return true;
		}
		return false;
	}
	public static void main(String[] args) {
		int[] arr1= {1,2,3};
		int[] arr2= {7,3};
		int[] arr3= {1,2,3};
		int[] arr4= {7,3,2};
		int[] arr5= {1,2,3};
		int[] arr6= {1,3};
		
		System.out.println(commonEnd(arr1,arr2));
		System.out.println(commonEnd(arr3,arr4));
		System.out.println(commonEnd(arr5,arr6));
	}

}
