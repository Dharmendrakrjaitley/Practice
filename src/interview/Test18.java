package interview;

import java.util.HashMap;
import java.util.Map;

public class Test18 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Given the beginning of a singly linked list head, reverse the list, and return the new beginning of the list.
//				 
//				Input: head = [0,1,2,3]
//				 
//				Output: [3,2,1,0]
		
		

//		Given an integer array nums, return true if any value appears more than once in the array, otherwise return false.
//				 
//				Example 1:
//				 
//				Input: nums = [1, 2, 3, 3]
//				 
//				Output: true
//				 
//				Example 2:
//				 
//				Input: nums = [1, 2, 3, 4]
//				 
//				Output: false

				 int[] arr=new int[] {1, 2, 3, 3};
				 Map<Integer,Integer> map=new HashMap<>();
				 for(int i=0;i<arr.length;i++) {
					 map.put(arr[i], map.getOrDefault(arr[i], 0)+1);
				 }
				 boolean flag=false;
				 for(Map.Entry<Integer, Integer> entry:map.entrySet() ) {
					 if(entry.getValue()>1) {
						 System.out.println("True");
						 flag=true;
						 break;
					 }
				 }
				 
				 if(!true)
					 System.out.println("False");
	
	
	}

}
