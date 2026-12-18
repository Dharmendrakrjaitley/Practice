package interview;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class Test19 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Find first 2 largest numbers in an array
		//Find first 3 largest numbers in an array
		//Move all negative numbers at the beginning
		//of an array and all positive numbers at the end
		int[] arr=new int[] {1,5,8,7,9,6,3,4};
		secondHighestElement(arr);
		thirdHighestElement(arr);
		reArrangeArrayElement();
		String str="aabcccddddss";
		System.out.println(frequencySort(str));
		
		
	}
	
	private static void reArrangeArrayElement() {
		int[] arr=new int[] {-9,5,-2,1,-15,7,12,-3,2};
		int j=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]<0) {
				if(i!=j) {
					int temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
				j++;
			}
		}
		
		for(int a:arr) {
			System.out.print(a + " ");
		}
		
		
	}

	private static void thirdHighestElement(int[] arr) {
		// TODO Auto-generated method stub
		int first=Integer.MIN_VALUE;
		int second=Integer.MIN_VALUE;
		int third=Integer.MIN_VALUE;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>first ) {
				third=second;
				second=first;
				first=arr[i];
			}else if(arr[i]>second) {
				third=second;
				second=arr[i];
			}else if(arr[i]>third){
				third=arr[i];
			}
		}
		
		System.out.println(first + " "+ second + " "+ third);
		
	}

	public static void secondHighestElement(int[] arr) {
		int first=Integer.MIN_VALUE;
		int second=Integer.MIN_VALUE;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>first ) {
				second=first;
				first=arr[i];
			}else if(arr[i]>second) {
				second=arr[i];
			}
		}
		System.out.println(first + " "+ second);
	}
	
	
	    public static String frequencySort(String s) {
	        Map<Character, Integer> map = new HashMap();
	        for (char c : s.toCharArray())
	            map.put(c, map.getOrDefault(c, 0) + 1);

	        PriorityQueue<Character> pq =
	            new PriorityQueue<>((a, b) -> map.get(b) - map.get(a));
	        pq.addAll(map.keySet());

	        StringBuilder sb = new StringBuilder();
	        while (!pq.isEmpty()) {
	            char c = pq.poll();
	            sb.append(String.valueOf(c).repeat(map.get(c)));
	        }
	        return sb.toString();
	    }
	


}
