package interview;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Test20 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// list of orders, find top 5 sold product within a month
		//list and month
		//order->quantity
//		talent@ibm.com, Maya C V <maya.c.v@ibm.com>, muskan.m7@ibm.com, Afsana Sardar <afsasar1@in.ibm.com>, gbscmt@in.ibm.com, IBM GBS Campus Recruitment <gbscampus@in.ibm.com>
//		order1- 1, 5, 1, date
//		1, 10, 1;
		
		List<List<Integer>> list=List.of(List.of(2,4,6),List.of(1,3,5),List.of(7,8,9));
		List<Integer> result=list.stream().flatMap(x->x.stream()).collect(Collectors.toList());
		System.out.println(result);
		
		Map<String,List<Integer>> map= Arrays.asList(1,2,3,4,5,6).stream().collect(Collectors.groupingBy(x->x%2==0 ? "Even": "Odd"));
		System.out.println(map);
		
		Arrays.stream(new int[] {1,2,3,4,5,6,7}).boxed().filter(x->x%2==0).forEach(x->System.out.println(x));
		
		Arrays.stream(new int[] {1,2,3,4,5,6,7}).boxed().sorted(Comparator.comparingInt(Integer::intValue).reversed())
		.forEach(x->System.out.print(x+ " "));
		System.out.println();
		Arrays.stream(new int[] {1,2,3,4,5,6,7}).boxed().sorted((a,b)->b.intValue()-a.intValue())
		.forEach(x->System.out.print(x + " "));
		System.out.println();
		Map<String,Integer> map2=Arrays.asList(1,2,3,4,5,6).stream()
		.collect(Collectors.groupingBy(x->x%2==0 ? "Even": "Odd",Collectors.summingInt(Integer::intValue)));
		System.out.println(map2);
		
	}

}
