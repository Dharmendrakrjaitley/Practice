package interview;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Test14 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str="hi my name is dharmendra kumar";
		List<String> listOfString= Arrays.stream(str.split(" "))
				.map(x->x.substring(0, 1).toUpperCase() + x.substring(1)).sorted(Comparator.comparing(String::length))
				.collect(Collectors.toList());
		System.out.println(listOfString);
		
		List<StringBuilder> listOfString1=Arrays.stream(str.split(" ")).map(x->new StringBuilder(x).reverse())
				//.map(x-> new String(x))
				.collect(Collectors.toList());
		System.out.println(listOfString1);
		
		String listOfString2=Arrays.stream(str.split(" ")).reduce((x,y)->y + " "+x).orElse("");
		//.collect(Collectors.toList());
		System.out.println(listOfString2);
		
		
		
		
		
		
	}

}
