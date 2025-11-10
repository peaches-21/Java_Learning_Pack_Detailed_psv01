// Definition (detailed):
// Set enforces uniqueness. HashSet uses hashing for O(1) average operations; TreeSet maintains sorted order using a tree structure.
// Choose HashSet for unordered unique collections and TreeSet when a sorted set is required.
//
// Example:
import java.util.*;
public class SetHashSetTreeSet { public static void main(String[] args){ Set<Integer> hs=new HashSet<>(Arrays.asList(3,1,2,1)); System.out.println(hs); Set<Integer> ts=new TreeSet<>(hs); System.out.println(ts); } }
/* Expected Output:
[1, 2, 3] (order may vary)
[1, 2, 3]
*/