package interview;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Test9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> list= List.of("abc","dharmendra","rahul","tharmendra");
	    List<String> result=list.stream()
	    .sorted(Comparator.comparing(String::length).reversed())
	    .limit(2).collect(Collectors.toList());
	    
	    System.out.println(result);
	}

}
