// Definition (detailed):
// filter selects elements; map transforms them. Chaining operations produces expressive data pipelines.
// Prefer readable chains and avoid expensive operations inside lambdas when performance matters.
//
// Example:
import java.util.*;
import java.util.stream.*;
public class StreamsFilterMap { public static void main(String[] args){ List<String> words=Arrays.asList("apple","banana","apricot"); List<String> r=words.stream().filter(w->w.startsWith("a")).map(String::toUpperCase).collect(Collectors.toList()); System.out.println(r); } }
/* Expected Output:
[APPLE, APRICOT]
*/