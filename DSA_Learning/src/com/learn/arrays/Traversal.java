package com.learn.arrays;

public class Traversal {

	public static void main(String[] args) {

		int[] arr1 = { 1, 2, 3, 4, 5 };

		int n = arr1.length;
		
		for(int i=0;i<n;i++) {
			System.out.println(arr1[i]);
		}
		
		int size = 5;
		
		int[] arr2 = new int[size];
		
		arr2[0] = 5;
		arr2[1] = 5;
		arr2[2] = 6;
		arr2[3] = 7;
		arr2[4] = 8;
		
		// Represents each ELEMENT and NOT INDEX
		for(int i: arr2) {
			System.out.println(i);
		}

	}

}
