package interview;

import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

public class Test21 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> list=List.of(1,2,3,4,5,6,7,8);
		Map<String,Integer>resultMap=list.stream()
				.collect(Collectors.groupingBy(x->x%2==0?"Even" : "Odd",Collectors.summingInt(Integer::intValue)));
		System.out.println(resultMap);
		
		Entry<String,Integer> result= list.stream()
		.collect(Collectors.groupingBy(x->x%2==0?"Even" : "Odd",Collectors.summingInt(Integer::intValue)))
		.entrySet().stream().max(Map.Entry.<String,Integer>comparingByValue()).orElse(null);
		System.out.println(result);
		
		int c= list.stream().reduce(3,(a,b)->a+b);
		System.out.println(c);
		
		
	}

}
