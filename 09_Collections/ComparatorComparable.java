// Definition (detailed):
// Comparable defines natural ordering via compareTo; Comparator is a separate strategy for ordering.
// Use Comparable for class-internal default ordering and Comparator for alternative orderings or complex comparisons.
//
// Example:
import java.util.*;
class Person implements Comparable<Person>{ String name; Person(String n){name=n;} public int compareTo(Person o){return name.compareTo(o.name);} public String toString(){return name;} }
public class ComparatorComparable { public static void main(String[] args){ List<Person> p=new ArrayList<>(Arrays.asList(new Person("B"), new Person("A"))); Collections.sort(p); System.out.println(p); } }
/* Expected Output:
[A, B]
*/