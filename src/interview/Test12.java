package interview;

import java.util.Arrays;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.OptionalLong;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import com.sun.jdi.LongValue;

public class Test12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="abccbd";
		int i=0;
		int j=str.length()-1;
		boolean flag=true;
		while(i<j) {
			if(str.charAt(i)!=str.charAt(j)) {
				System.out.println("Not palindrom");
				flag=false;
				break;
			}
			i++;
			j--;
		}
		if(flag)
		System.out.println("It's palindrom");
		//7875058872
		
		//highest repeating integer
		int[] arr=new int[] {1,2,3,1,2,3,5,6,7,8,5,6,7,8,8,8,8,8,8,8,8,1,1,1};
		Map.Entry<Integer, Long> res= Arrays.stream(arr).boxed()
		.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
		.entrySet()
		.stream()
		.max(Map.Entry.comparingByValue())
		.orElse(null);
		
		System.out.println(res);
		
		//2nd highest repeating integer
		Optional<Map.Entry<Integer, Long>> res1= Arrays.stream(arr).boxed().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
		.entrySet().stream()
		.sorted(Map.Entry.<Integer, Long>comparingByValue().reversed())
		.skip(1)
		.findFirst();
		System.out.println(res1);
		
		// palindrome check for string
		String str1="xyzzyx";
		boolean isPalindrome=IntStream.range(0, str1.length()/2).allMatch(x->str.charAt(x)==str.charAt(x));
		System.out.println(isPalindrome);
		
		
	}

}
