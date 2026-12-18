package interview;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test15 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//pen,pencil,paper,pen,pencil,paper,pen,pencil,pen
		List<String> list=List.of("pen","pencil","paper","pen","pencil","paper","pen","pencil","pen","paper");
		Optional<Entry<String,Long>> result= list.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
		.entrySet().stream().sorted(Map.Entry.<String,Long>comparingByValue().reversed()).skip(1).findFirst();
		
		Long count=result.get().getValue();
	 list.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
				.entrySet().stream().filter(x->x.getValue()==count).forEach(x-> System.out.println(x.getKey()+ " " + x.getValue()));
	 
	 
	 
	
	}

}
