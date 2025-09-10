package com.codegnan.arrays;

public class MaxEnd3 {

		    public static int[] maxEnd3(int[] nums) {
		        int max = (nums[0] > nums[2]) ? nums[0] : nums[2];

		        nums[0] = max;
		        nums[1] = max;
		        nums[2] = max;

		        return nums;
		    }

		    public static void main(String[] args) {
		        int[] a = {1, 2, 3};
		        int[] b = {11, 5, 9};
		        int[] c = {2, 11, 20};

		        System.out.println(java.util.Arrays.toString(maxEnd3(a)));
		        System.out.println(java.util.Arrays.toString(maxEnd3(b))); 
		        System.out.println(java.util.Arrays.toString(maxEnd3(c))); 
		    }

	}
