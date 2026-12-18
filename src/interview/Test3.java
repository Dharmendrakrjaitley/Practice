package interview;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="banana";
		Map<Character,Long> occuranceOfCharacter=str.chars()
				.mapToObj(c->(char)c)
				.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		System.out.println(occuranceOfCharacter);
		List<String> ls=List.of("Dharmendra","Rahul","jf");
		Optional<String> result= ls.stream().sorted(Comparator.comparingInt(String::length).reversed()).findFirst();
		if(result.isPresent()) {
			System.out.println(result.get());
		}
		//remove duplicate
		String str2="Dharmendra";
		String result1=str2.chars().mapToObj(c->(char)c).distinct().map(String::valueOf).collect(Collectors.joining());
		System.out.println("Distinct Element: "+ result1);
		
		//reverse the string
		String result3=str2.chars().mapToObj(c->String.valueOf((char)c)).reduce("",(s1,s2)->s2+s1);
		System.out.println(result3);
		
	}

}
