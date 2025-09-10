package com.codegnan.arrays;

public class FrequencyCounter {

	public static void main(String[] args) {
		int [] array= {1,2,3,2,1,4,3,5,1};
		
		boolean[] proceed=new boolean[array.length];
		for(int i=0;i<array.length;i++) {
			
			if(proceed[i]) {
				continue;
			}
			int count=1;
		for(int j=i+1;j<array.length;j++) {
			if(array[j]==array[i]) {
		count++;
		proceed[j]=true;
			
		}
	}
		System.out.println(array[i]+ " Occurs "+count+" times");
	}
}
}
