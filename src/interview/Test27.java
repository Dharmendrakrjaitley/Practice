package interview;

public class Test27 {
    static void main() {
        int i=128;
        int j=128;
        Integer k=128;
        Integer l=128;
        Integer m=127;
        Integer n=127;
        System.out.println(i==j);
        System.out.println(k==l);
        System.out.println(k.equals(l));
        System.out.println(m==n);

        Integer a = 127, b = 127;
        System.out.println(a == b);       // true  (cached)

        Integer c = 128, d = 128;
        System.out.println(c == d);       // false (different objects)
        System.out.println(c.equals(d));  // true  (value equality)



    }

}
/*
* == compares object references (memory addresses) for reference types, not numeric values.

When you autobox an int into an Integer (Integer.valueOf(i)), Java uses an internal cache (IntegerCache)
*  for values from -128 to 127 by default. Inside that range, two boxed instances can point to the same cached object;
* outside it, separate heap objects are allocated.
*
* */