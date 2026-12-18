package interview;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="onebyone";
		Map<Character, Long> result=str.chars().mapToObj(c->(char)c)
				.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		
		Character result1= result.entrySet().stream()
				.filter(x->x.getValue()==1)
				.map(x->x.getKey()).findFirst().orElse(null);
		System.out.println(result1);
		result.forEach((x,y)->{
		if(y==1) {
			System.out.println(x + " "+ y);
			
		}
		});
		
		//result.entrySet().forEach(x->x.getValue()==1);
		Map<Character,Integer> map=new LinkedHashMap<>();
		for(int i=0;i<str.length();i++) {
			char c=str.charAt(i);
			map.put(c, map.getOrDefault(c, 0)+1);
		}
		
		for(Map.Entry<Character, Integer> enty:map.entrySet()) {
			if(enty.getValue()==1) {
				System.out.println(enty.getKey());
				break;
			}
		}
		
	}

}

 





