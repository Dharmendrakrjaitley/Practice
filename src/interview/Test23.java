package interview;

import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test23 {

	public static void main(String[] args) {
		String str="HelloWorld";
		Map<String,Long> map= Arrays.stream(str.split(""))
				.collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new ,Collectors.counting()));
		System.out.println(map);
		
		List<String> listOfCharacter=Arrays.stream(str.split(""))
				.sorted(String.CASE_INSENSITIVE_ORDER).collect(Collectors.toList());
		System.out.println(listOfCharacter);
		
		List<Integer> list=Arrays.asList(1,2,5,2,7,4,9,6);
		List<Integer> resultedList=list.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		System.out.println(resultedList);
		
		
		
	}

}
