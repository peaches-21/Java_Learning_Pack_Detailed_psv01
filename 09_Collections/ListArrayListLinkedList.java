// Definition (detailed):
// List is an ordered collection. ArrayList offers random access and amortized constant-time append; LinkedList offers cheap insertions/removals at ends.
// Choose based on access patterns: many indexed reads favor ArrayList; many insertions/removals favor LinkedList.
//
// Example:
import java.util.*;
public class ListArrayListLinkedList { public static void main(String[] args){ List<Integer> a=new ArrayList<>(Arrays.asList(1,2,3)); List<Integer> l=new LinkedList<>(a); System.out.println(a); System.out.println(l); } }
/* Expected Output:
[1, 2, 3]
[1, 2, 3]
*/