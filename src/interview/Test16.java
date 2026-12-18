package interview;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test16 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Given an array of positive integers arr[], return the second largest element from the array. 
		//If the second largest element doesn't exist then return -1.
//				Note: The second largest element should not be equal to the largest element.
//				Examples:
//				Input: arr[] = [12, 35, 1, 10, 34, 1]Output: 34
		
		//List<Integer> list=List.of(12,12,35,35,1,10,34,1);
		List<Integer> list=List.of(1,1);
		//12,12,35,1,10,34,1
		
		Integer result=list.stream().distinct().sorted(Comparator.comparingInt(Integer::intValue).reversed()).skip(1).findFirst().orElse(-1);
		System.out.println(result);
		
		
	}

}
