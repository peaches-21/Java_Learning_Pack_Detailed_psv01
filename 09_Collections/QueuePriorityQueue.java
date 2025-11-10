// Definition (detailed):
// Queue is FIFO; PriorityQueue orders elements by natural order or comparator. Use appropriate queue type for buffering or scheduling.
// Be mindful of null handling and comparator contracts.
//
// Example:
import java.util.*;
public class QueuePriorityQueue { public static void main(String[] args){ Queue<Integer> q=new LinkedList<>(); q.add(5); q.add(6); System.out.println(q.poll()); PriorityQueue<Integer> pq=new PriorityQueue<>(); pq.add(3); pq.add(1); System.out.println(pq.poll()); } }
/* Expected Output:
5
1
*/