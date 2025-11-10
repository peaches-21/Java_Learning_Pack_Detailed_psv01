// Definition (detailed):
// Streams provide a pipeline for processing sequences with operations like filter, map, and reduce. They support lazy evaluation and parallel execution.
// Understand difference between intermediate (lazy) and terminal (eager) operations to control execution and performance.
//
// Example:
import java.util.*;
import java.util.stream.*;
public class StreamsIntro { public static void main(String[] args){ List<Integer> nums=Arrays.asList(1,2,3,4); System.out.println(nums.stream().filter(n->n%2==0).collect(Collectors.toList())); } }
/* Expected Output:
[2, 4]
*/