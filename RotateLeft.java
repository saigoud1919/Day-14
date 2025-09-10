package com.codegnan.arrays;

public class RotateLeft {

		    public static int[] rotateLeft3(int[] nums) {
		        int[] result = new int[3];
		        result[0] = nums[1]; 
		        result[1] = nums[2]; 
		        result[2] = nums[0];  
		        return result;
		    }

		    public static void main(String[] args) {
		        int[] a = {1, 2, 3};
		        int[] b = {5, 11, 9};
		        int[] c = {7, 0, 0};
		        System.out.println(java.util.Arrays.toString(rotateLeft3(a)));
		        System.out.println(java.util.Arrays.toString(rotateLeft3(b))); 
		        System.out.println(java.util.Arrays.toString(rotateLeft3(c))); 

	}

}
