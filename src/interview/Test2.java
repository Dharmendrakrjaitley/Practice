package interview;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		int[] arr=new int[] {1,3,4,5,7,-8,3,12,15};
//		HashMap<Integer,Integer> hashMap=new HashMap<>();
//		int value=10;
//		for(int i=0;i<arr.length;i++)
//		{
//			int temp=value-arr[i];
//			if(hashMap.containsKey(temp))
//			{
//				System.out.println("Numbers are : " + arr[i] + " " + temp);
//			}
//			else {
//				hashMap.put(arr[i], hashMap.getOrDefault(arr[i], 0)+1);
//			}
//		}
		
		String str="dharmendra";
		
		Map<Character,Long> resultMap= str.chars()
				.mapToObj(c->(char)c)
				.collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new, Collectors.counting()));
	    Optional<Map.Entry<Character,Long> >result=resultMap.entrySet().stream().filter(x->x.getValue()==1).findFirst();
	    if(result.isPresent())
	    {
	    	System.out.println(result.get());
	    }
	    
	    str.chars().mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(x-> "aeiou".indexOf(x)==-1 ? "Consonent" :"Vowel" ))
	    .forEach((x,y)->{
	    	System.out.println(x + " "+ y);
	    });

        String temp=str.toLowerCase();
        System.out.println(temp);
        System.out.println(temp);
	
	}

}
