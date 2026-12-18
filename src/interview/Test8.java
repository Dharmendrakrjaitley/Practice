package interview;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Test8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Find the  Contiguous subarray that has the maximum possible sum.
//		arr = [31, -41, 59, 26, -53, 58, 97, -93, -23, 84]
//
//		[59, 26, -53, 58, 97] with total sum 187.
		
		List<Integer> list=List.of(1,-2,5,-6,8,9);
		List<Integer> result=list.stream().filter(x->x>0).collect(Collectors.toList());
		System.out.println(result);
		Map<String,List<Integer>> NumberMap= list.stream().collect(Collectors.groupingBy(x->x>0?"positive":"Negative"));
		System.out.println(NumberMap);
		Map<String,List<Integer>> NumberMap2=list.stream().collect(Collectors.groupingBy(x->x%2==0?"Even":"Odd"));
		System.out.println(NumberMap2);
		
		Optional<Integer> result1=list.stream().max(Comparator.comparingInt(Integer::intValue));
		System.out.println(result1.get());
		Integer result2= list.stream().reduce(0, (a,b)->a+b);
		System.out.println("Sum: "+  result2);
		
		int result3=list.stream().mapToInt(Integer::intValue).sum();
		System.out.println("Sum: "+  result3);
		
		
		// palindrome check
		
		String str="abccba";
		boolean pal=IntStream.range(0,str.length()/2).allMatch(i ->str.charAt(i)==str.charAt(str.length()-1-i));
		System.out.println("Palindrom: " + pal);
				
	}

}
