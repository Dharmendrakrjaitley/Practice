package interview;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;


public class Test1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> list=Arrays.asList("DHarmendra","Kumar","Hello","Hi");
		list.stream().filter(x->x.startsWith("H",1)).forEach(x->System.out.println(x));
		//group by length
		list.stream().collect(Collectors.groupingBy(String::length)).entrySet().stream()
		.forEach(x->System.out.println(x.getKey()+ "  "+ x.getValue()));
		
		int[] arr=new int[] {1,1,2,3,4,5,3,4,7};
		Arrays.stream(arr).boxed().collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).forEach((x,y)->{
			System.out.println(x+ " "+ y);
		});;
		
	}

}
