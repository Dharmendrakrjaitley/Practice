package interview;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test25 {
    public static void main(String[] args) {
        System.out.println("Hello");
        List<Integer> list=List.of(1,2,3,4,5);
        var result=list.stream().filter(x->x%2==0).collect(Collectors.toList());
        System.out.println(result);

        String str="My Name is Dharmendra Kumar";
        Map<String , List<String>> seq= Arrays.stream(str.split("")).filter(x->!x.isBlank())
        .collect(Collectors.groupingBy(x->"aeiou".contains(x) ? "Vowel" : "Consonent"));
        System.out.println(seq);

       //List<Integer> list1= Stream.of(1,2,3).toList();
       //list1.add(6);

       List<Integer> list2= Stream.of(1,2,3).collect(Collectors.toList());
       list2.add(6);
       System.out.println(list2);
       List<Integer> list3=List.of(1,2,3,4,5,6,7);
       Map<String, List<Integer>> result2=list3.stream()
       .collect(Collectors.groupingBy(x->x%2==0 ? "Even" : "Odd"));
       System.out.println(result2);
    }
}
