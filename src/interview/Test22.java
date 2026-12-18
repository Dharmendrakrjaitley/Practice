package interview;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Test22 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str="java is great and great is a java";
		//str.split(" ");
		Arrays.stream(str.split(" ")).collect(Collectors.groupingBy(s->s, Collectors.counting()))
		.entrySet().stream().filter(x->x.getValue()>1).forEach(x->System.out.println(x.getKey()));
		
		char[] charA=str.toCharArray();
		
		Map<Object, Long> result=Arrays.stream(str.split("")).collect(Collectors.groupingBy(c->c,Collectors.counting()));
		System.out.println(result);
		
		
		int[] arr=new int[] {1,34,67,100,101,78,2};
		List<String> list=Arrays.stream(arr).boxed().map(x->String.valueOf(x)).filter(x->x.startsWith(String.valueOf(1))).collect(Collectors.toList());
	
		System.out.println(list);
	}

}
