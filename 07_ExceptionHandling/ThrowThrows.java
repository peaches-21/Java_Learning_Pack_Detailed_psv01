// Definition (detailed):
// throw raises an exception explicitly; throws declares that a method may propagate checked exceptions to callers.
// Use throws in method signatures for checked exceptions and throw to signal error conditions.
//
// Example:
import java.io.IOException;
public class ThrowThrows { static void mayFail() throws IOException { throw new IOException("fail"); } public static void main(String[] args){ try{ mayFail(); } catch(IOException e){ System.out.println("caught: "+e.getMessage()); } } }
/* Expected Output:
caught: fail
*/