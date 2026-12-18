package interview;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Test26 {
    static void main() {
        List<Integer> list= List.of(1,2,3,4,5,6,7,8,9);
        Map<String,List<Integer>> OddEvenMap= list.stream()
                .collect(Collectors.groupingBy(x->x%2==0 ? "Even" : "Odd"));
        System.out.println(OddEvenMap);
    }
}
