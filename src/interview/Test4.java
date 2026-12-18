package interview;

import java.util.Arrays;

public class Test4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//sort the array using bubble sort
		int[] arr=new int[] {30,40,10,15,20,16};
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length -1 -i;j++) {
				if(arr[j]>arr[j+1]) {
					int temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
			}
		}
		for(int a:arr) {
			System.out.println(a);
		}
	}

}
