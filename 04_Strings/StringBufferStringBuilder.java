// Definition (detailed):
// StringBuffer is synchronized (thread-safe) but slower; StringBuilder is unsynchronized and faster for single-threaded use.
// Use StringBuilder for performance when concatenating in loops; prefer String for immutability when simple operations suffice.
//
// Example:
public class StringBufferStringBuilder {
    public static void main(String[] args){
        StringBuilder sb = new StringBuilder();
        sb.append("a").append("b").append("c"); System.out.println(sb.toString());
    }
}
/* Expected Output:
abc
*/